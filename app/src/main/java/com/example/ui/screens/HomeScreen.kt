package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.AppTab
import com.example.ui.PsychoUiState
import com.example.ui.components.LocalBannerImage
import com.example.ui.components.PsychoCard
import com.example.ui.components.PsychoOutlinedButton
import com.example.ui.components.PsychoPrimaryButton
import com.example.ui.components.TagPill
import com.example.ui.components.formatInr
import com.example.ui.theme.Borderline
import com.example.ui.theme.CardDark
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LiveGreen
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.PureWhite
import com.example.ui.theme.ZincMuted

@Composable
fun HomeScreen(
    state: PsychoUiState,
    onNavigate: (AppTab) -> Unit
) {
    val liveAndUpcomingCount = state.tournaments.count { it.status != "Completed" }
    val featuredMatches = state.tournaments.take(2)
    val featuredSquads = state.squads.take(2)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Welcome Hero Card with crisp separated arena banner
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = CardDark,
                border = BorderStroke(1.dp, Borderline)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(176.dp)
                    ) {
                        LocalBannerImage(
                            resId = R.drawable.img_natural_hero_1798388544198,
                            contentDescription = "Natural mountain night landscape banner",
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(44.dp)
                                .align(Alignment.BottomCenter)
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(Color.Transparent, CardDark)
                                    )
                                )
                        )
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = ObsidianBlack,
                            border = BorderStroke(1.dp, Borderline),
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(PureWhite)
                                )
                                Text(
                                    text = "WELCOME BACK, ${state.profile.ign.uppercase()}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PureWhite
                                )
                            }
                        }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 18.dp, end = 18.dp, top = 6.dp, bottom = 18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "PSYCHO eSPORTS",
                                style = MaterialTheme.typography.displayLarge,
                                color = PureWhite
                            )
                            Text(
                                text = "India's competitive monochrome arena for Free Fire tournaments, role-based squad building, and real-time team comms.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = ZincMuted
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            PsychoPrimaryButton(
                                text = "Join Match",
                                onClick = { onNavigate(AppTab.TOURNAMENTS) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("home_join_tournament_button"),
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.EmojiEvents,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            )
                            PsychoOutlinedButton(
                                text = "Find Squad",
                                onClick = { onNavigate(AppTab.TEAM_FINDER) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("home_find_squad_button"),
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.Groups,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(10.dp),
                                color = ObsidianBlack,
                                border = BorderStroke(1.dp, Borderline)
                            ) {
                                Column(
                                    modifier = Modifier.padding(vertical = 10.dp, horizontal = 12.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = liveAndUpcomingCount.toString(),
                                        style = MaterialTheme.typography.headlineLarge,
                                        color = PureWhite
                                    )
                                    Text(
                                        text = "LIVE & UPCOMING",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = ZincMuted
                                    )
                                }
                            }
                            Surface(
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(10.dp),
                                color = ObsidianBlack,
                                border = BorderStroke(1.dp, Borderline)
                            ) {
                                Column(
                                    modifier = Modifier.padding(vertical = 10.dp, horizontal = 12.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = state.squads.size.toString(),
                                        style = MaterialTheme.typography.headlineLarge,
                                        color = PureWhite
                                    )
                                    Text(
                                        text = "OPEN SQUADS",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = ZincMuted
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Quick Action Row: Custom Rooms + Coin Wallet
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PsychoCard(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("home_custom_rooms_card"),
                    onClick = { onNavigate(AppTab.TOURNAMENTS) },
                    contentPadding = 14.dp
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(PureWhite),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.SportsEsports,
                                contentDescription = "Custom Rooms",
                                tint = ObsidianBlack,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Text(
                            text = "CUSTOM ROOMS",
                            style = MaterialTheme.typography.titleLarge,
                            color = PureWhite
                        )
                        Text(
                            text = "Daily scrims with instant Room ID access.",
                            style = MaterialTheme.typography.bodySmall,
                            color = ZincMuted,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                PsychoCard(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("home_wallet_card"),
                    onClick = { onNavigate(AppTab.WALLET) },
                    contentPadding = 14.dp
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(PureWhite),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AccountBalanceWallet,
                                contentDescription = "Wallet",
                                tint = ObsidianBlack,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Text(
                            text = "${formatInr(state.walletBalance)} COINS",
                            style = MaterialTheme.typography.titleLarge,
                            fontFamily = JetBrainsMonoFontFamily,
                            color = PureWhite,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Add coins or request UPI payout.",
                            style = MaterialTheme.typography.bodySmall,
                            color = ZincMuted,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        // Featured Matches section
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.EmojiEvents,
                        contentDescription = null,
                        tint = PureWhite,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "MATCHES",
                        style = MaterialTheme.typography.headlineMedium,
                        color = PureWhite
                    )
                }
                TextButton(
                    onClick = { onNavigate(AppTab.TOURNAMENTS) },
                    modifier = Modifier.testTag("home_view_all_matches_btn")
                ) {
                    Text(
                        text = "View All",
                        style = MaterialTheme.typography.labelMedium,
                        color = ZincMuted
                    )
                }
            }
        }

        items(featuredMatches, key = { "home_t_${it.id}" }) { tournament ->
            PsychoCard(
                onClick = { onNavigate(AppTab.TOURNAMENTS) },
                contentPadding = 14.dp
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TagPill(text = tournament.game)
                            TagPill(
                                text = tournament.status,
                                dotColor = if (tournament.status == "Ongoing") LiveGreen else null
                            )
                        }
                        Text(
                            text = tournament.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = PureWhite,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Prize: ₹${formatInr(tournament.prizePool)} • Entry: ${tournament.entryFee}",
                            style = MaterialTheme.typography.bodySmall,
                            color = ZincMuted
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = PureWhite,
                        modifier = Modifier.height(40.dp)
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "View",
                                style = MaterialTheme.typography.labelLarge,
                                color = ObsidianBlack,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        item {
            HorizontalDivider(color = Borderline.copy(alpha = 0.6f))
        }

        // Open Teams & Squads section
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Groups,
                        contentDescription = null,
                        tint = PureWhite,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "TEAMS & SQUADS",
                        style = MaterialTheme.typography.headlineMedium,
                        color = PureWhite
                    )
                }
                TextButton(
                    onClick = { onNavigate(AppTab.TEAM_FINDER) },
                    modifier = Modifier.testTag("home_view_all_teams_btn")
                ) {
                    Text(
                        text = "View All",
                        style = MaterialTheme.typography.labelMedium,
                        color = ZincMuted
                    )
                }
            }
        }

        items(featuredSquads, key = { "home_s_${it.id}" }) { squad ->
            PsychoCard(
                onClick = { onNavigate(AppTab.TEAM_FINDER) },
                contentPadding = 14.dp
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TagPill(text = squad.rankReq)
                            Text(
                                text = "Cap: ${squad.captain}",
                                style = MaterialTheme.typography.bodySmall,
                                color = ZincMuted
                            )
                        }
                        Text(
                            text = squad.name,
                            style = MaterialTheme.typography.titleMedium,
                            color = PureWhite,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Needs: ${squad.neededRoles.joinToString(", ")}",
                            style = MaterialTheme.typography.bodySmall,
                            color = ZincMuted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = ObsidianBlack,
                        border = BorderStroke(1.dp, Borderline),
                        modifier = Modifier.height(40.dp)
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 14.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Explore",
                                style = MaterialTheme.typography.labelLarge,
                                color = PureWhite
                            )
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}
