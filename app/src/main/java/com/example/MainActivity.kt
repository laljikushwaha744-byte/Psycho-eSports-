package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.AppTab
import com.example.ui.MainViewModel
import com.example.ui.PsychoUiState
import com.example.ui.components.BrandCrest
import com.example.ui.components.formatInr
import com.example.ui.screens.AdminScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.CreateTeamDialog
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.RoomCredentialsDialog
import com.example.ui.screens.TeamFinderScreen
import com.example.ui.screens.TournamentsScreen
import com.example.ui.screens.WalletScreen
import com.example.ui.theme.Borderline
import com.example.ui.theme.CardDark
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.PsychoEsportsTheme
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.ZincDim
import com.example.ui.theme.ZincMuted
import kotlinx.coroutines.flow.collectLatest

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.BLACK),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.parseColor("#0A0A0A"))
        )
        setContent {
            PsychoEsportsTheme {
                PsychoEsportsApp()
            }
        }
    }
}

private data class NavDestination(
    val tab: AppTab,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val phoneDestinations = listOf(
    NavDestination(AppTab.HOME, Icons.Rounded.Home, Icons.Outlined.Home),
    NavDestination(AppTab.TOURNAMENTS, Icons.Rounded.EmojiEvents, Icons.Outlined.EmojiEvents),
    NavDestination(AppTab.TEAM_FINDER, Icons.Rounded.Groups, Icons.Outlined.Groups),
    NavDestination(AppTab.CHAT, Icons.Rounded.ChatBubble, Icons.Outlined.ChatBubbleOutline),
    NavDestination(AppTab.WALLET, Icons.Rounded.AccountBalanceWallet, Icons.Outlined.AccountBalanceWallet)
)

private val expandedDestinations = phoneDestinations + listOf(
    NavDestination(AppTab.PROFILE, Icons.Rounded.Person, Icons.Outlined.PersonOutline),
    NavDestination(AppTab.ADMIN, Icons.Rounded.AdminPanelSettings, Icons.Outlined.AdminPanelSettings)
)

@Composable
fun PsychoEsportsApp(vm: MainViewModel = viewModel()) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    val roomModalTournament by vm.roomModalTournament.collectAsStateWithLifecycle()
    val showCreateTeam by vm.showCreateTeamModal.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        vm.toastEvent.collectLatest { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    if (!state.isLoggedIn) {
        Scaffold(
            containerColor = ObsidianBlack,
            snackbarHost = {
                SnackbarHost(snackbarHostState) { data ->
                    PsychoSnackbar(data.visuals.message)
                }
            },
            contentWindowInsets = WindowInsets(0, 0, 0, 0)
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                AuthScreen(
                    onLogin = vm::login,
                    onSignUp = vm::signUp
                )
            }
        }
        return
    }

    // Back press returns to Home from any secondary tab
    BackHandler(enabled = state.activeTab != AppTab.HOME) {
        vm.switchTab(AppTab.HOME)
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack)
    ) {
        val isExpanded = maxWidth >= 840.dp

        Scaffold(
            containerColor = ObsidianBlack,
            contentWindowInsets = if (isExpanded) WindowInsets.safeDrawing else WindowInsets(0, 0, 0, 0),
            snackbarHost = {
                SnackbarHost(snackbarHostState) { data ->
                    PsychoSnackbar(data.visuals.message)
                }
            },
            topBar = {
                if (!isExpanded) {
                    PsychoTopBar(
                        state = state,
                        onOpenWallet = { vm.switchTab(AppTab.WALLET) },
                        onOpenProfile = { vm.switchTab(AppTab.PROFILE) },
                        onOpenAdmin = { vm.switchTab(AppTab.ADMIN) }
                    )
                }
            },
            bottomBar = {
                if (!isExpanded) {
                    NavigationBar(
                        containerColor = SurfaceDark,
                        contentColor = PureWhite,
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        phoneDestinations.forEach { dest ->
                            val selected = state.activeTab == dest.tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { vm.switchTab(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.tab.label
                                    )
                                },
                                label = {
                                    Text(
                                        text = dest.tab.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = ObsidianBlack,
                                    selectedTextColor = PureWhite,
                                    indicatorColor = PureWhite,
                                    unselectedIconColor = ZincDim,
                                    unselectedTextColor = ZincDim
                                ),
                                modifier = Modifier.testTag("nav_${dest.tab.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isExpanded) {
                    NavigationRail(
                        containerColor = SurfaceDark,
                        contentColor = PureWhite,
                        modifier = Modifier.fillMaxHeight(),
                        header = {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(vertical = 12.dp)
                            ) {
                                BrandCrest(size = 42.dp, textSize = 24)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "PSYCHO",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PureWhite
                                )
                            }
                        }
                    ) {
                        expandedDestinations.forEach { dest ->
                            val selected = state.activeTab == dest.tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { vm.switchTab(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.tab.label
                                    )
                                },
                                label = {
                                    Text(
                                        text = dest.tab.label,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = ObsidianBlack,
                                    selectedTextColor = PureWhite,
                                    indicatorColor = PureWhite,
                                    unselectedIconColor = ZincDim,
                                    unselectedTextColor = ZincDim
                                ),
                                modifier = Modifier.testTag("rail_${dest.tab.name.lowercase()}")
                            )
                        }
                    }
                    VerticalDivider(color = Borderline)
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = if (isExpanded) 960.dp else 640.dp)
                    ) {
                        when (state.activeTab) {
                            AppTab.HOME -> HomeScreen(
                                state = state,
                                onNavigate = vm::switchTab
                            )
                            AppTab.TOURNAMENTS -> TournamentsScreen(
                                state = state,
                                onSelectFilter = vm::setTournamentFilter,
                                onJoinTournament = vm::joinTournament,
                                onOpenRoomModal = vm::openRoomModal
                            )
                            AppTab.TEAM_FINDER -> TeamFinderScreen(
                                state = state,
                                onSetMode = vm::setFinderMode,
                                onSetRoleFilter = vm::setFinderRoleFilter,
                                onOpenCreateTeam = vm::openCreateTeamModal,
                                onApplySquad = vm::applyToSquad,
                                onInviteAgent = vm::inviteAgent
                            )
                            AppTab.CHAT -> ChatScreen(
                                state = state,
                                onSelectChat = vm::selectChat,
                                onSendMessage = vm::sendMessage,
                                onShareUid = vm::shareUidInChat
                            )
                            AppTab.WALLET -> WalletScreen(
                                state = state,
                                onAddCoins = vm::addCoins,
                                onWithdrawCoins = vm::withdrawCoins,
                                onClearError = vm::clearWalletError
                            )
                            AppTab.PROFILE -> ProfileScreen(
                                state = state,
                                onSaveProfile = vm::saveProfile,
                                onOpenAdmin = { vm.switchTab(AppTab.ADMIN) },
                                onLogout = vm::logout,
                                onCopied = vm::showMessage
                            )
                            AppTab.ADMIN -> AdminScreen(
                                state = state,
                                onCreateTournament = vm::adminCreateTournament,
                                onSaveRoom = vm::adminSaveRoom,
                                onDeleteTournament = vm::adminDeleteTournament,
                                onToggleVerifySquad = vm::adminToggleVerify,
                                onDeleteSquad = vm::adminDeleteSquad
                            )
                        }
                    }
                }
            }
        }
    }

    // Room ID & Password Modal
    roomModalTournament?.let { tournament ->
        RoomCredentialsDialog(
            tournament = tournament,
            onDismiss = vm::closeRoomModal,
            onCopied = vm::showMessage
        )
    }

    // Create Team Modal
    if (showCreateTeam) {
        CreateTeamDialog(
            onDismiss = vm::closeCreateTeamModal,
            onCreate = vm::createSquad
        )
    }
}

@Composable
private fun PsychoTopBar(
    state: PsychoUiState,
    onOpenWallet: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenAdmin: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = ObsidianBlack
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    BrandCrest(size = 34.dp, textSize = 20)
                    Text(
                        text = "PSYCHO eSPORTS",
                        style = MaterialTheme.typography.titleLarge,
                        color = PureWhite,
                        maxLines = 1
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    // Wallet Coin Pill
                    Surface(
                        onClick = onOpenWallet,
                        shape = RoundedCornerShape(8.dp),
                        color = CardDark,
                        border = BorderStroke(1.dp, if (state.activeTab == AppTab.WALLET) PureWhite else Borderline),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("topbar_wallet_chip")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.MonetizationOn,
                                contentDescription = "Wallet coins",
                                tint = PureWhite,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = formatInr(state.walletBalance),
                                style = MaterialTheme.typography.labelMedium,
                                fontFamily = JetBrainsMonoFontFamily,
                                color = PureWhite,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    // Admin Shortcut Icon Button
                    IconButton(
                        onClick = onOpenAdmin,
                        modifier = Modifier.testTag("topbar_admin_button")
                    ) {
                        Icon(
                            imageVector = if (state.activeTab == AppTab.ADMIN) Icons.Rounded.AdminPanelSettings else Icons.Outlined.AdminPanelSettings,
                            contentDescription = "Admin Panel",
                            tint = if (state.activeTab == AppTab.ADMIN) PureWhite else ZincMuted
                        )
                    }

                    // Profile Avatar Button
                    IconButton(
                        onClick = onOpenProfile,
                        modifier = Modifier.testTag("topbar_profile_button")
                    ) {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (state.activeTab == AppTab.PROFILE) PureWhite else CardDark),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = state.profile.ign.ifBlank { "PS" }.take(2).uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (state.activeTab == AppTab.PROFILE) ObsidianBlack else PureWhite,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
            HorizontalDivider(color = Borderline)
        }
    }
}

@Composable
private fun PsychoSnackbar(message: String) {
    Snackbar(
        containerColor = PureWhite,
        contentColor = ObsidianBlack,
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.padding(12.dp)
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.labelLarge,
            color = ObsidianBlack,
            fontWeight = FontWeight.SemiBold
        )
    }
}
