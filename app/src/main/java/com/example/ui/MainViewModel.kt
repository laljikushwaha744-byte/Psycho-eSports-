package com.example.ui

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.ChatMessageEntity
import com.example.data.ChatThreadEntity
import com.example.data.FreeAgentEntity
import com.example.data.PlayerProfileEntity
import com.example.data.PsychoRepository
import com.example.data.SquadEntity
import com.example.data.TournamentEntity
import com.example.data.WalletTransactionEntity
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class AppTab(val label: String) {
    HOME("Home"),
    TOURNAMENTS("Matches"),
    TEAM_FINDER("Teams"),
    CHAT("Chat"),
    WALLET("Wallet"),
    PROFILE("Profile"),
    ADMIN("Admin")
}

data class PsychoUiState(
    val isLoggedIn: Boolean = false,
    val activeTab: AppTab = AppTab.HOME,
    val profile: PlayerProfileEntity = PlayerProfileEntity(
        id = 1,
        ign = "Psycho_Viper",
        uid = "5182930412",
        game = "Free Fire",
        role = "Rusher",
        rank = "Grandmaster",
        kd = "5.40",
        availability = "Evening (6PM - 11PM)",
        language = "Hindi / English"
    ),
    val tournaments: List<TournamentEntity> = emptyList(),
    val squads: List<SquadEntity> = emptyList(),
    val freeAgents: List<FreeAgentEntity> = emptyList(),
    val chatThreads: List<ChatThreadEntity> = emptyList(),
    val chatMessages: List<ChatMessageEntity> = emptyList(),
    val activeChatId: String = "c1",
    val walletBalance: Int = 500,
    val transactions: List<WalletTransactionEntity> = emptyList(),
    val tournamentFilter: String = "All",
    val finderMode: String = "squads", // "squads" or "players"
    val finderRoleFilter: String = "All",
    val walletError: String? = null
)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = application.getSharedPreferences("psycho_esports_prefs", Context.MODE_PRIVATE)
    private val repo = PsychoRepository(AppDatabase.getInstance(application).psychoDao())

    private val _isLoggedIn = MutableStateFlow(prefs.getBoolean(KEY_LOGGED_IN, false))
    private val _activeTab = MutableStateFlow(AppTab.HOME)
    private val _activeChatId = MutableStateFlow("c1")
    private val _tournamentFilter = MutableStateFlow("All")
    private val _finderMode = MutableStateFlow("squads")
    private val _finderRoleFilter = MutableStateFlow("All")
    private val _walletError = MutableStateFlow<String?>(null)

    private val _toastEvent = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val toastEvent: SharedFlow<String> = _toastEvent.asSharedFlow()

    private val _roomModalTournament = MutableStateFlow<TournamentEntity?>(null)
    val roomModalTournament: StateFlow<TournamentEntity?> = _roomModalTournament.asStateFlow()

    private val _showCreateTeamModal = MutableStateFlow(false)
    val showCreateTeamModal: StateFlow<Boolean> = _showCreateTeamModal.asStateFlow()

    init {
        viewModelScope.launch {
            repo.ensureSeeded()
        }
    }

    private val coreDataFlow = combine(
        repo.profileFlow,
        repo.tournamentsFlow,
        repo.squadsFlow,
        repo.freeAgentsFlow
    ) { profile, tournaments, squads, agents ->
        CoreData(profile, tournaments, squads, agents)
    }

    private val commsWalletFlow = combine(
        repo.chatThreadsFlow,
        repo.chatMessagesFlow,
        repo.walletBalanceFlow,
        repo.transactionsFlow
    ) { threads, messages, balance, tx ->
        CommsWalletData(threads, messages, balance, tx)
    }

    private val navFilterFlow = combine(
        _isLoggedIn,
        _activeTab,
        _activeChatId,
        _tournamentFilter,
        _finderMode
    ) { loggedIn, tab, chatId, tFilter, fMode ->
        NavFilterData(loggedIn, tab, chatId, tFilter, fMode)
    }

    val uiState: StateFlow<PsychoUiState> = combine(
        coreDataFlow,
        commsWalletFlow,
        navFilterFlow,
        _finderRoleFilter,
        _walletError
    ) { core, cw, nav, roleFilter, wError ->
        PsychoUiState(
            isLoggedIn = nav.loggedIn,
            activeTab = nav.tab,
            profile = core.profile,
            tournaments = core.tournaments,
            squads = core.squads,
            freeAgents = core.agents,
            chatThreads = cw.threads,
            chatMessages = cw.messages,
            activeChatId = cw.threads.find { it.id == nav.chatId }?.id
                ?: cw.threads.firstOrNull()?.id
                ?: "c1",
            walletBalance = cw.balance,
            transactions = cw.transactions,
            tournamentFilter = nav.tFilter,
            finderMode = nav.fMode,
            finderRoleFilter = roleFilter,
            walletError = wError
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = PsychoUiState(isLoggedIn = _isLoggedIn.value)
    )

    fun login() {
        prefs.edit().putBoolean(KEY_LOGGED_IN, true).apply()
        _isLoggedIn.value = true
        _activeTab.value = AppTab.HOME
        toast("Welcome back to PSYCHO eSPORTS!")
    }

    fun signUp(ign: String, uid: String, game: String, role: String) {
        viewModelScope.launch {
            val current = uiState.value.profile
            repo.saveProfile(
                current.copy(
                    ign = ign.trim(),
                    uid = uid.trim(),
                    game = game,
                    role = role
                )
            )
            prefs.edit().putBoolean(KEY_LOGGED_IN, true).apply()
            _isLoggedIn.value = true
            _activeTab.value = AppTab.HOME
            toast("Account created! Welcome ${ign.trim()}")
        }
    }

    fun logout() {
        prefs.edit().putBoolean(KEY_LOGGED_IN, false).apply()
        _isLoggedIn.value = false
        toast("Logged out successfully")
    }

    fun switchTab(tab: AppTab) {
        _activeTab.value = tab
    }

    fun setTournamentFilter(filter: String) {
        _tournamentFilter.value = filter
    }

    fun joinTournament(tournament: TournamentEntity) {
        viewModelScope.launch {
            repo.joinTournament(tournament)
            toast("Joined ${tournament.title}!")
        }
    }

    fun openRoomModal(tournament: TournamentEntity) {
        _roomModalTournament.value = tournament
    }

    fun closeRoomModal() {
        _roomModalTournament.value = null
    }

    fun setFinderMode(mode: String) {
        _finderMode.value = mode
    }

    fun setFinderRoleFilter(role: String) {
        _finderRoleFilter.value = role
    }

    fun openCreateTeamModal() {
        _showCreateTeamModal.value = true
    }

    fun closeCreateTeamModal() {
        _showCreateTeamModal.value = false
    }

    fun createSquad(name: String, game: String, rankReq: String, roles: List<String>, notes: String) {
        if (roles.isEmpty()) {
            toast("Select at least 1 needed role")
            return
        }
        viewModelScope.launch {
            repo.createSquad(
                name = name.trim(),
                game = game,
                captain = uiState.value.profile.ign,
                rankReq = rankReq.trim(),
                roles = roles,
                notes = notes.trim()
            )
            _showCreateTeamModal.value = false
            _finderMode.value = "squads"
            toast("Squad \"${name.trim()}\" posted!")
        }
    }

    fun applyToSquad(squad: SquadEntity) {
        viewModelScope.launch {
            repo.applyToSquad(squad)
            toast("Applied to ${squad.name}")
        }
    }

    fun inviteAgent(agent: FreeAgentEntity) {
        viewModelScope.launch {
            repo.inviteAgent(agent)
            toast("Invited ${agent.ign} to squad")
        }
    }

    fun selectChat(threadId: String) {
        _activeChatId.value = threadId
    }

    fun sendMessage(text: String) {
        val threadId = uiState.value.activeChatId
        if (text.isBlank()) return
        viewModelScope.launch {
            repo.sendMessage(threadId, text)
        }
    }

    fun shareUidInChat() {
        val p = uiState.value.profile
        sendMessage("My ${p.game} UID: ${p.uid} (${p.role})")
    }

    fun saveProfile(profile: PlayerProfileEntity) {
        viewModelScope.launch {
            repo.saveProfile(profile)
            toast("Profile saved successfully!")
        }
    }

    fun addCoins(amount: Int, method: String) {
        if (amount < 10) {
            toast("Minimum 10 coins required.")
            return
        }
        viewModelScope.launch {
            repo.addCoins(amount, method)
            toast("Added $amount coins to wallet!")
        }
    }

    fun withdrawCoins(amount: Int, upiId: String) {
        viewModelScope.launch {
            val result = repo.withdrawCoins(amount, upiId.trim())
            result.onSuccess {
                _walletError.value = null
                toast("Withdrawal requested for $amount coins!")
            }.onFailure { err ->
                val msg = err.message ?: "Unable to process withdrawal."
                _walletError.value = msg
                toast(msg)
            }
        }
    }

    fun clearWalletError() {
        _walletError.value = null
    }

    fun adminCreateTournament(
        title: String,
        game: String,
        status: String,
        prizePool: Int,
        entryFee: String,
        maxSlots: Int,
        mapMode: String,
        roomId: String,
        roomPass: String
    ) {
        viewModelScope.launch {
            repo.createTournament(
                title = title.trim(),
                game = game,
                status = status,
                prizePool = prizePool,
                entryFee = entryFee.trim(),
                maxSlots = maxSlots.coerceAtLeast(2),
                mapMode = mapMode.trim(),
                roomId = roomId.trim(),
                roomPass = roomPass.trim()
            )
            toast("Tournament published!")
        }
    }

    fun adminSaveRoom(tournament: TournamentEntity, roomId: String, roomPass: String) {
        viewModelScope.launch {
            repo.updateRoomCredentials(tournament, roomId.trim(), roomPass.trim())
            toast("Updated Room ID for ${tournament.title}")
        }
    }

    fun adminDeleteTournament(id: String) {
        viewModelScope.launch {
            repo.deleteTournament(id)
            toast("Tournament deleted")
        }
    }

    fun adminToggleVerify(squad: SquadEntity) {
        viewModelScope.launch {
            repo.toggleSquadVerified(squad)
            toast("${squad.name} ${if (!squad.verified) "verified" else "unverified"}")
        }
    }

    fun adminDeleteSquad(id: String) {
        viewModelScope.launch {
            repo.deleteSquad(id)
            toast("Squad removed")
        }
    }

    fun showMessage(msg: String) = toast(msg)

    private fun toast(msg: String) {
        _toastEvent.tryEmit(msg)
    }

    private data class CoreData(
        val profile: PlayerProfileEntity,
        val tournaments: List<TournamentEntity>,
        val squads: List<SquadEntity>,
        val agents: List<FreeAgentEntity>
    )

    private data class CommsWalletData(
        val threads: List<ChatThreadEntity>,
        val messages: List<ChatMessageEntity>,
        val balance: Int,
        val transactions: List<WalletTransactionEntity>
    )

    private data class NavFilterData(
        val loggedIn: Boolean,
        val tab: AppTab,
        val chatId: String,
        val tFilter: String,
        val fMode: String
    )

    companion object {
        private const val KEY_LOGGED_IN = "is_logged_in"
    }
}
