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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.R
import com.example.data.TournamentEntity
import com.example.ui.PsychoUiState
import com.example.ui.components.LocalBannerImage
import com.example.ui.components.PsychoCard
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
import com.example.ui.theme.ZincTrack

@Composable
fun TournamentsScreen(
    state: PsychoUiState,
    onSelectFilter: (String) -> Unit,
    onJoinTournament: (TournamentEntity) -> Unit,
    onOpenRoomModal: (TournamentEntity) -> Unit
) {
    val filters = listOf("All", "Upcoming", "Ongoing", "Completed")
    val totalPrizePool = state.tournaments.sumOf { it.prizePool }
    val filtered = state.tournaments.filter {
        state.tournamentFilter == "All" || it.status == state.tournamentFilter
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Season 04 Hero Banner (crisp separated image strip)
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
                            .height(144.dp)
                    ) {
                        LocalBannerImage(
                            resId = R.drawable.img_natural_tournaments_1798388544397,
                            contentDescription = "Dark pine forest and lake landscape banner",
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(36.dp)
                                .align(Alignment.BottomCenter)
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(Color.Transparent, CardDark)
                                    )
                                )
                        )
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(14.dp)
                        ) {
                            TagPill(text = "Season 04 Live", dotColor = LiveGreen)
                        }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 18.dp, end = 18.dp, top = 4.dp, bottom = 18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "COMPETE. DOMINATE. WIN.",
                            style = MaterialTheme.typography.headlineLarge,
                            color = PureWhite
                        )
                        Text(
                            text = "Join high-stakes Free Fire custom rooms, verify your squad, and climb the Psycho eSports leaderboard.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ZincMuted
                        )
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
                                    modifier = Modifier.padding(12.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = state.tournaments.size.toString(),
                                        style = MaterialTheme.typography.headlineMedium,
                                        color = PureWhite
                                    )
                                    Text(
                                        text = "MATCHES",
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
                                    modifier = Modifier.padding(12.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "₹${formatInr(totalPrizePool)}",
                                        style = MaterialTheme.typography.headlineMedium,
                                        color = PureWhite
                                    )
                                    Text(
                                        text = "PRIZE POOL",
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

        // Status Filter Pills
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                items(filters) { filter ->
                    val isSelected = state.tournamentFilter == filter
                    Surface(
                        onClick = { onSelectFilter(filter) },
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("tournament_filter_${filter.lowercase()}"),
                        shape = RoundedCornerShape(10.dp),
                        color = if (isSelected) PureWhite else CardDark,
                        border = BorderStroke(1.dp, if (isSelected) PureWhite else Borderline)
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 18.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = filter,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (isSelected) ObsidianBlack else ZincMuted,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            )
                        }
                    }
                }
            }
        }

        if (filtered.isEmpty()) {
            item {
                PsychoCard(contentPadding = 28.dp) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.EmojiEvents,
                            contentDescription = null,
                            tint = ZincMuted,
                            modifier = Modifier.size(32.dp)
                        )
                        Text(
                            text = "No tournaments found for this filter.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ZincMuted
                        )
                    }
                }
            }
        } else {
            items(filtered, key = { it.id }) { tournament ->
                TournamentCard(
                    tournament = tournament,
                    onJoin = { onJoinTournament(tournament) },
                    onViewRoom = { onOpenRoomModal(tournament) }
                )
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun TournamentCard(
    tournament: TournamentEntity,
    onJoin: () -> Unit,
    onViewRoom: () -> Unit
) {
    val isLive = tournament.status == "Ongoing"
    val isEnded = tournament.status == "Completed"
    val isFull = tournament.filledSlots >= tournament.maxSlots
    val progress = if (tournament.maxSlots > 0) {
        (tournament.filledSlots.toFloat() / tournament.maxSlots.toFloat()).coerceIn(0f, 1f)
    } else 0f

    PsychoCard(contentPadding = 16.dp) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TagPill(text = tournament.game)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (isLive) {
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(LiveGreen)
                        )
                    }
                    Text(
                        text = tournament.status,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isLive) PureWhite else ZincMuted
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = tournament.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = PureWhite,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${tournament.mapMode} • ${tournament.dateLabel}",
                    style = MaterialTheme.typography.bodySmall,
                    color = ZincMuted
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
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "PRIZE POOL",
                            style = MaterialTheme.typography.labelSmall,
                            color = ZincMuted
                        )
                        Text(
                            text = "₹${formatInr(tournament.prizePool)}",
                            style = MaterialTheme.typography.titleLarge,
                            color = PureWhite
                        )
                    }
                }
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    color = ObsidianBlack,
                    border = BorderStroke(1.dp, Borderline)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "ENTRY FEE",
                            style = MaterialTheme.typography.labelSmall,
                            color = ZincMuted
                        )
                        Text(
                            text = tournament.entryFee,
                            style = MaterialTheme.typography.titleLarge,
                            color = PureWhite
                        )
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Slots Filled",
                        style = MaterialTheme.typography.bodySmall,
                        color = ZincMuted
                    )
                    Text(
                        text = "${tournament.filledSlots}/${tournament.maxSlots}",
                        style = MaterialTheme.typography.bodySmall,
                        fontFamily = JetBrainsMonoFontFamily,
                        color = PureWhite,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(50)),
                    color = PureWhite,
                    trackColor = ZincTrack
                )
            }

            if (tournament.joined) {
                PsychoPrimaryButton(
                    text = "View Room ID",
                    onClick = onViewRoom,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("view_room_${tournament.id}"),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Key,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                )
            } else {
                PsychoPrimaryButton(
                    text = when {
                        isEnded -> "Ended"
                        isFull -> "Full"
                        else -> "Join Match"
                    },
                    onClick = onJoin,
                    enabled = !isEnded && !isFull,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("join_match_${tournament.id}")
                )
            }
        }
    }
}

@Composable
fun RoomCredentialsDialog(
    tournament: TournamentEntity,
    onDismiss: () -> Unit,
    onCopied: (String) -> Unit
) {
    val clipboard = LocalClipboardManager.current
    val roomIdText = tournament.roomId.ifBlank { "Not Set" }
    val roomPassText = tournament.roomPass.ifBlank { "Not Set" }

    Dialog(onDismissRequest = onDismiss) {
        PsychoCard(contentPadding = 20.dp) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "CUSTOM ROOM CREDENTIALS",
                            style = MaterialTheme.typography.labelSmall,
                            color = ZincMuted
                        )
                        Text(
                            text = tournament.title,
                            style = MaterialTheme.typography.headlineMedium,
                            color = PureWhite,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Close dialog",
                            tint = ZincMuted
                        )
                    }
                }

                CredentialCopyRow(
                    label = "Room ID",
                    value = roomIdText,
                    canCopy = tournament.roomId.isNotBlank(),
                    onCopy = {
                        clipboard.setText(AnnotatedString(tournament.roomId))
                        onCopied("Copied Room ID: ${tournament.roomId}")
                    }
                )

                CredentialCopyRow(
                    label = "Password",
                    value = roomPassText,
                    canCopy = tournament.roomPass.isNotBlank(),
                    onCopy = {
                        clipboard.setText(AnnotatedString(tournament.roomPass))
                        onCopied("Copied Password: ${tournament.roomPass}")
                    }
                )

                Text(
                    text = "Do not share room credentials outside your registered squad.",
                    style = MaterialTheme.typography.bodySmall,
                    color = ZincMuted
                )

                PsychoPrimaryButton(
                    text = "Close",
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun CredentialCopyRow(
    label: String,
    value: String,
    canCopy: Boolean,
    onCopy: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        color = ObsidianBlack,
        border = BorderStroke(1.dp, Borderline)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = label.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = ZincMuted
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleLarge,
                    fontFamily = JetBrainsMonoFontFamily,
                    color = PureWhite
                )
            }
            if (canCopy) {
                Surface(
                    onClick = onCopy,
                    shape = RoundedCornerShape(8.dp),
                    color = CardDark,
                    border = BorderStroke(1.dp, Borderline),
                    modifier = Modifier.height(48.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ContentCopy,
                            contentDescription = "Copy $label",
                            tint = PureWhite,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "Copy",
                            style = MaterialTheme.typography.labelMedium,
                            color = PureWhite
                        )
                    }
                }
            }
        }
    }
}
