package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PsychoRepository(private val dao: PsychoDao) {
    val profileFlow: Flow<PlayerProfileEntity> = dao.observeProfile().map { it ?: defaultProfile() }
    val tournamentsFlow: Flow<List<TournamentEntity>> = dao.observeTournaments()
    val squadsFlow: Flow<List<SquadEntity>> = dao.observeSquads()
    val freeAgentsFlow: Flow<List<FreeAgentEntity>> = dao.observeFreeAgents()
    val chatThreadsFlow: Flow<List<ChatThreadEntity>> = dao.observeChatThreads()
    val chatMessagesFlow: Flow<List<ChatMessageEntity>> = dao.observeChatMessages()
    val walletBalanceFlow: Flow<Int> = dao.observeWallet().map { it?.balanceCoins ?: 0 }
    val transactionsFlow: Flow<List<WalletTransactionEntity>> = dao.observeTransactions()

    suspend fun ensureSeeded() {
        val hasProfile = dao.getProfileOnce() != null
        val hasTournaments = dao.countTournaments() > 0
        val hasWallet = dao.getWalletOnce() != null

        if (!hasProfile) {
            dao.upsertProfile(defaultProfile())
        }
        if (!hasTournaments) {
            val baseTime = System.currentTimeMillis()
            dao.upsertTournaments(
                listOf(
                    TournamentEntity(
                        id = "t1",
                        title = "Psycho Pro Series S4 - Bermuda",
                        game = "Free Fire",
                        status = "Ongoing",
                        prizePool = 15000,
                        entryFee = "Free",
                        mapMode = "Bermuda • Squad",
                        dateLabel = "LIVE NOW",
                        maxSlots = 48,
                        filledSlots = 48,
                        joined = true,
                        roomId = "8849201",
                        roomPass = "PSYCHO26",
                        createdAt = baseTime + 400
                    ),
                    TournamentEntity(
                        id = "t2",
                        title = "Free Fire Clash Squad Cup",
                        game = "Free Fire",
                        status = "Upcoming",
                        prizePool = 8000,
                        entryFee = "₹50",
                        mapMode = "Bermuda • 4v4",
                        dateLabel = "Today, 9:00 PM",
                        maxSlots = 32,
                        filledSlots = 24,
                        joined = false,
                        roomId = "4491022",
                        roomPass = "FF900",
                        createdAt = baseTime + 300
                    ),
                    TournamentEntity(
                        id = "t3",
                        title = "Midnight Free Fire T3 Scrims",
                        game = "Free Fire",
                        status = "Upcoming",
                        prizePool = 3000,
                        entryFee = "Free",
                        mapMode = "Kalahari • Squad",
                        dateLabel = "Tonight, 11:30 PM",
                        maxSlots = 48,
                        filledSlots = 36,
                        joined = false,
                        roomId = "",
                        roomPass = "",
                        createdAt = baseTime + 200
                    ),
                    TournamentEntity(
                        id = "t4",
                        title = "Raipur City Showdown",
                        game = "Free Fire",
                        status = "Completed",
                        prizePool = 10000,
                        entryFee = "Free",
                        mapMode = "Purgatory • Squad",
                        dateLabel = "Ended Yesterday",
                        maxSlots = 48,
                        filledSlots = 48,
                        joined = false,
                        roomId = "1102938",
                        roomPass = "DONE",
                        createdAt = baseTime + 100
                    )
                )
            )
            dao.upsertSquads(
                listOf(
                    SquadEntity(
                        id = "s1",
                        name = "Team ShadowX FF",
                        game = "Free Fire",
                        captain = "Shadow_IGL",
                        rankReq = "Heroic+",
                        neededRolesCsv = "Rusher,Sniper",
                        notes = "Daily T2 scrims 8 PM - 11 PM. Good mic required.",
                        verified = true,
                        applied = false,
                        createdAt = baseTime + 300
                    ),
                    SquadEntity(
                        id = "s2",
                        name = "Desi Rebels FF",
                        game = "Free Fire",
                        captain = "Rebel_Amit",
                        rankReq = "Grandmaster",
                        neededRolesCsv = "IGL,Supporter",
                        notes = "Tournament roster lock this Sunday. Hindi comms.",
                        verified = true,
                        applied = false,
                        createdAt = baseTime + 200
                    ),
                    SquadEntity(
                        id = "s3",
                        name = "Vanguard Zero",
                        game = "Free Fire",
                        captain = "Zero_Clutch",
                        rankReq = "Heroic+",
                        neededRolesCsv = "Sniper,Supporter",
                        notes = "Looking for calm long-range support & nader.",
                        verified = false,
                        applied = false,
                        createdAt = baseTime + 100
                    )
                )
            )
            dao.upsertFreeAgents(
                listOf(
                    FreeAgentEntity("p1", "Aarav_AWM", "Free Fire", "Sniper", "Grandmaster", "6.12", "Evening (6PM - 11PM)", "Hindi", false),
                    FreeAgentEntity("p2", "Karan_RushFF", "Free Fire", "Rusher", "Grandmaster", "4.85", "Night (10PM - 3AM)", "Hindi / English", false),
                    FreeAgentEntity("p3", "Vortex_IGL", "Free Fire", "IGL", "Heroic", "3.90", "Evening (6PM - 11PM)", "English", false),
                    FreeAgentEntity("p4", "NadeGod_Rohan", "Free Fire", "Supporter", "Heroic", "4.10", "Morning (8AM - 12PM)", "Hindi", false),
                    FreeAgentEntity("p5", "SN_Phantom", "Free Fire", "Sniper", "Heroic", "4.12", "Night (10PM - 3AM)", "English", false),
                    FreeAgentEntity("p6", "Aegis_Nade", "Free Fire", "Supporter", "Grandmaster", "3.65", "Evening (6PM - 11PM)", "Hindi", false)
                )
            )
            dao.upsertChatThreads(
                listOf(
                    ChatThreadEntity("c1", "Psycho Alpha Squad", "PA", "Group", "Squad Group • 4 Members", 0),
                    ChatThreadEntity("c2", "Shadow_IGL", "SI", "DM", "Direct Message • Free Fire", 1),
                    ChatThreadEntity("c3", "Rebel_Amit", "RA", "DM", "Direct Message • Free Fire", 2)
                )
            )
            dao.insertChatMessages(
                listOf(
                    ChatMessageEntity("m1", "c1", "Shadow_IGL", "Bhai log 9 PM wala custom ready hai.", "8:45 PM", false, baseTime - 30000),
                    ChatMessageEntity("m2", "c1", "Aarav_AWM", "Main online hoon, AWM practice done.", "8:46 PM", false, baseTime - 20000),
                    ChatMessageEntity("m3", "c1", "You", "Entry done, waiting for Room ID.", "8:47 PM", true, baseTime - 10000),
                    ChatMessageEntity("m4", "c2", "Shadow_IGL", "Yo Viper, kal T2 scrims me rusher slot khali hai. Khelega?", "Yesterday", false, baseTime - 40000),
                    ChatMessageEntity("m5", "c3", "Rebel_Amit", "Share UID bhai, friend request bhej raha hu.", "2d ago", false, baseTime - 50000)
                )
            )
        }
        if (!hasWallet) {
            dao.upsertWallet(WalletEntity(id = 1, balanceCoins = 500))
            dao.insertTransactions(
                listOf(
                    WalletTransactionEntity(
                        id = "tx1",
                        type = "credit",
                        title = "Welcome Bonus",
                        method = "System",
                        amount = 500,
                        status = "Completed",
                        dateLabel = "Today",
                        timestamp = System.currentTimeMillis()
                    )
                )
            )
        }
    }

    suspend fun saveProfile(profile: PlayerProfileEntity) {
        dao.upsertProfile(profile.copy(id = 1))
    }

    suspend fun joinTournament(tournament: TournamentEntity) {
        if (tournament.joined || tournament.status == "Completed" || tournament.filledSlots >= tournament.maxSlots) return
        val nextSlots = (tournament.filledSlots + 1).coerceAtMost(tournament.maxSlots)
        dao.upsertTournament(tournament.copy(joined = true, filledSlots = nextSlots))
    }

    suspend fun createTournament(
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
        dao.upsertTournament(
            TournamentEntity(
                id = "t${System.currentTimeMillis()}",
                title = title,
                game = game,
                status = status,
                prizePool = prizePool,
                entryFee = entryFee,
                mapMode = mapMode,
                dateLabel = if (status == "Ongoing") "LIVE NOW" else "Scheduled",
                maxSlots = maxSlots,
                filledSlots = 0,
                joined = false,
                roomId = roomId,
                roomPass = roomPass,
                createdAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun updateRoomCredentials(tournament: TournamentEntity, roomId: String, roomPass: String) {
        dao.upsertTournament(tournament.copy(roomId = roomId, roomPass = roomPass))
    }

    suspend fun deleteTournament(id: String) {
        dao.deleteTournamentById(id)
    }

    suspend fun createSquad(name: String, game: String, captain: String, rankReq: String, roles: List<String>, notes: String) {
        dao.upsertSquad(
            SquadEntity(
                id = "s${System.currentTimeMillis()}",
                name = name,
                game = game,
                captain = captain,
                rankReq = rankReq,
                neededRolesCsv = roles.joinToString(","),
                notes = notes,
                verified = false,
                applied = false,
                createdAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun applyToSquad(squad: SquadEntity) {
        if (squad.applied) return
        dao.upsertSquad(squad.copy(applied = true))
    }

    suspend fun toggleSquadVerified(squad: SquadEntity) {
        dao.upsertSquad(squad.copy(verified = !squad.verified))
    }

    suspend fun deleteSquad(id: String) {
        dao.deleteSquadById(id)
    }

    suspend fun inviteAgent(agent: FreeAgentEntity) {
        if (agent.invited) return
        dao.upsertFreeAgent(agent.copy(invited = true))
    }

    suspend fun sendMessage(threadId: String, text: String) {
        val clean = text.trim()
        if (clean.isEmpty()) return
        dao.insertChatMessage(
            ChatMessageEntity(
                id = "m${System.currentTimeMillis()}",
                threadId = threadId,
                sender = "You",
                text = clean,
                timeLabel = currentTimeLabel(),
                isMe = true,
                timestamp = System.currentTimeMillis()
            )
        )
    }

    suspend fun addCoins(amount: Int, method: String) {
        val current = dao.getWalletOnce()?.balanceCoins ?: 0
        dao.upsertWallet(WalletEntity(id = 1, balanceCoins = current + amount))
        dao.insertTransaction(
            WalletTransactionEntity(
                id = "tx${System.currentTimeMillis()}",
                type = "credit",
                title = "Added $amount Coins",
                method = method,
                amount = amount,
                status = "Completed",
                dateLabel = currentTimeLabel(),
                timestamp = System.currentTimeMillis()
            )
        )
    }

    suspend fun withdrawCoins(amount: Int, upiId: String): Result<Unit> {
        val current = dao.getWalletOnce()?.balanceCoins ?: 0
        if (amount < 50) {
            return Result.failure(IllegalArgumentException("Minimum withdrawal is 50 coins."))
        }
        if (upiId.isBlank()) {
            return Result.failure(IllegalArgumentException("Please enter your UPI ID or payout number."))
        }
        if (amount > current) {
            return Result.failure(IllegalArgumentException("Insufficient coin balance."))
        }
        dao.upsertWallet(WalletEntity(id = 1, balanceCoins = current - amount))
        dao.insertTransaction(
            WalletTransactionEntity(
                id = "tx${System.currentTimeMillis()}",
                type = "debit",
                title = "Withdraw to $upiId",
                method = "UPI Payout",
                amount = amount,
                status = "Pending",
                dateLabel = currentTimeLabel(),
                timestamp = System.currentTimeMillis()
            )
        )
        return Result.success(Unit)
    }

    private fun currentTimeLabel(): String {
        return SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date())
    }

    private fun defaultProfile() = PlayerProfileEntity(
        id = 1,
        ign = "Psycho_Viper",
        uid = "5182930412",
        game = "Free Fire",
        role = "Rusher",
        rank = "Grandmaster",
        kd = "5.40",
        availability = "Evening (6PM - 11PM)",
        language = "Hindi / English"
    )
}
