package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddCircleOutline
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.SquadEntity
import com.example.data.TournamentEntity
import com.example.ui.PsychoUiState
import com.example.ui.components.PsychoCard
import com.example.ui.components.PsychoDropdownField
import com.example.ui.components.PsychoOutlinedButton
import com.example.ui.components.PsychoPrimaryButton
import com.example.ui.components.PsychoTextField
import com.example.ui.components.TagPill
import com.example.ui.theme.Borderline
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.PureWhite
import com.example.ui.theme.ZincMuted

@Composable
fun AdminScreen(
    state: PsychoUiState,
    onCreateTournament: (
        title: String,
        game: String,
        status: String,
        prizePool: Int,
        entryFee: String,
        maxSlots: Int,
        mapMode: String,
        roomId: String,
        roomPass: String
    ) -> Unit,
    onSaveRoom: (TournamentEntity, roomId: String, roomPass: String) -> Unit,
    onDeleteTournament: (String) -> Unit,
    onToggleVerifySquad: (SquadEntity) -> Unit,
    onDeleteSquad: (String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var game by remember { mutableStateOf("Free Fire") }
    var status by remember { mutableStateOf("Upcoming") }
    var prizePool by remember { mutableStateOf("") }
    var entryFee by remember { mutableStateOf("") }
    var maxSlots by remember { mutableStateOf("48") }
    var mapMode by remember { mutableStateOf("") }
    var roomId by remember { mutableStateOf("") }
    var roomPass by remember { mutableStateOf("") }
    var formError by remember { mutableStateOf<String?>(null) }

    val verifiedCount = state.squads.count { it.verified }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = ObsidianBlack,
                    border = BorderStroke(1.dp, Borderline)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lock,
                            contentDescription = null,
                            tint = ZincMuted,
                            modifier = Modifier.size(12.dp)
                        )
                        Text(
                            text = "ADMIN ACCESS",
                            style = MaterialTheme.typography.labelSmall,
                            color = ZincMuted
                        )
                    }
                }
                Text(
                    text = "COMMAND CENTER",
                    style = MaterialTheme.typography.displayMedium,
                    color = PureWhite
                )
                Text(
                    text = "Create tournaments, publish Room ID/Passwords, and manage squads.",
                    style = MaterialTheme.typography.bodySmall,
                    color = ZincMuted
                )
            }
        }

        // Quick Stats 2x2 Grid
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AdminStatCard("Tournaments", state.tournaments.size.toString(), Modifier.weight(1f))
                    AdminStatCard("Active Squads", state.squads.size.toString(), Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AdminStatCard("Free Agents", state.freeAgents.size.toString(), Modifier.weight(1f))
                    AdminStatCard("Verified Teams", verifiedCount.toString(), Modifier.weight(1f))
                }
            }
        }

        // Create Tournament Form
        item {
            PsychoCard(contentPadding = 18.dp) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AddCircleOutline,
                            contentDescription = null,
                            tint = PureWhite,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "CREATE TOURNAMENT",
                            style = MaterialTheme.typography.titleLarge,
                            color = PureWhite
                        )
                    }

                    PsychoTextField(
                        value = title,
                        onValueChange = { title = it; formError = null },
                        label = "Title",
                        placeholder = "e.g. Psycho Night Scrims #12",
                        modifier = Modifier.testTag("admin_tournament_title_input")
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        PsychoDropdownField(
                            label = "Game",
                            selected = game,
                            options = listOf("Free Fire"),
                            onSelect = { game = it },
                            modifier = Modifier.weight(1f)
                        )
                        PsychoDropdownField(
                            label = "Status",
                            selected = status,
                            options = listOf("Upcoming", "Ongoing", "Completed"),
                            onSelect = { status = it },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        PsychoTextField(
                            value = prizePool,
                            onValueChange = { prizePool = it.filter(Char::isDigit); formError = null },
                            label = "Prize Pool (₹)",
                            placeholder = "5000",
                            mono = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f)
                        )
                        PsychoTextField(
                            value = entryFee,
                            onValueChange = { entryFee = it; formError = null },
                            label = "Entry Fee",
                            placeholder = "Free or ₹50",
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        PsychoTextField(
                            value = maxSlots,
                            onValueChange = { maxSlots = it.filter(Char::isDigit) },
                            label = "Max Slots",
                            placeholder = "48",
                            mono = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f)
                        )
                        PsychoTextField(
                            value = mapMode,
                            onValueChange = { mapMode = it; formError = null },
                            label = "Map / Mode",
                            placeholder = "Bermuda • Squad",
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        PsychoTextField(
                            value = roomId,
                            onValueChange = { roomId = it },
                            label = "Room ID",
                            placeholder = "Optional",
                            mono = true,
                            modifier = Modifier.weight(1f)
                        )
                        PsychoTextField(
                            value = roomPass,
                            onValueChange = { roomPass = it },
                            label = "Room Password",
                            placeholder = "Optional",
                            mono = true,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    if (formError != null) {
                        Text(
                            text = formError.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }

                    PsychoPrimaryButton(
                        text = "Publish Tournament",
                        onClick = {
                            val prize = prizePool.toIntOrNull()
                            when {
                                title.isBlank() || prize == null || entryFee.isBlank() || mapMode.isBlank() -> {
                                    formError = "Please fill Title, Prize Pool, Entry Fee, and Map/Mode."
                                }
                                else -> {
                                    onCreateTournament(
                                        title,
                                        game,
                                        status,
                                        prize,
                                        entryFee,
                                        maxSlots.toIntOrNull() ?: 48,
                                        mapMode,
                                        roomId,
                                        roomPass
                                    )
                                    title = ""
                                    prizePool = ""
                                    entryFee = ""
                                    maxSlots = "48"
                                    mapMode = ""
                                    roomId = ""
                                    roomPass = ""
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("admin_publish_tournament_button")
                    )
                }
            }
        }

        // Update Room Credentials Header
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Key,
                    contentDescription = null,
                    tint = PureWhite,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = "UPDATE ROOM CREDENTIALS",
                    style = MaterialTheme.typography.headlineMedium,
                    color = PureWhite
                )
            }
        }

        items(state.tournaments, key = { "adm_t_${it.id}" }) { tournament ->
            AdminRoomEditorCard(
                tournament = tournament,
                onSave = { idVal, passVal -> onSaveRoom(tournament, idVal, passVal) },
                onDelete = { onDeleteTournament(tournament.id) }
            )
        }

        // Manage Registered Squads Header
        item {
            Text(
                text = "MANAGE REGISTERED SQUADS",
                style = MaterialTheme.typography.headlineMedium,
                color = PureWhite,
                modifier = Modifier.padding(top = 6.dp)
            )
        }

        items(state.squads, key = { "adm_s_${it.id}" }) { squad ->
            PsychoCard(contentPadding = 14.dp) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = squad.name,
                                style = MaterialTheme.typography.titleMedium,
                                color = PureWhite,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${squad.game} • Cap: ${squad.captain}",
                                style = MaterialTheme.typography.bodySmall,
                                color = ZincMuted
                            )
                        }
                        TagPill(
                            text = if (squad.verified) "Verified" else "Pending",
                            filled = squad.verified
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PsychoOutlinedButton(
                            text = if (squad.verified) "Unverify" else "Verify",
                            onClick = { onToggleVerifySquad(squad) },
                            modifier = Modifier.weight(1f)
                        )
                        PsychoOutlinedButton(
                            text = "Delete",
                            onClick = { onDeleteSquad(squad.id) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun AdminStatCard(label: String, value: String, modifier: Modifier = Modifier) {
    PsychoCard(modifier = modifier, contentPadding = 14.dp) {
        Column {
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = ZincMuted
            )
            Text(
                text = value,
                style = MaterialTheme.typography.displayMedium,
                color = PureWhite
            )
        }
    }
}

@Composable
private fun AdminRoomEditorCard(
    tournament: TournamentEntity,
    onSave: (String, String) -> Unit,
    onDelete: () -> Unit
) {
    var roomId by remember(tournament.id, tournament.roomId) { mutableStateOf(tournament.roomId) }
    var roomPass by remember(tournament.id, tournament.roomPass) { mutableStateOf(tournament.roomPass) }

    PsychoCard(contentPadding = 14.dp) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = tournament.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = PureWhite,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                TextButton(onClick = onDelete) {
                    Text(
                        text = "Delete",
                        style = MaterialTheme.typography.labelMedium,
                        color = ZincMuted
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PsychoTextField(
                    value = roomId,
                    onValueChange = { roomId = it },
                    label = "Room ID",
                    placeholder = "Not Set",
                    mono = true,
                    modifier = Modifier.weight(1f)
                )
                PsychoTextField(
                    value = roomPass,
                    onValueChange = { roomPass = it },
                    label = "Password",
                    placeholder = "Not Set",
                    mono = true,
                    modifier = Modifier.weight(1f)
                )
            }
            PsychoOutlinedButton(
                text = "Save Room Credentials",
                onClick = { onSave(roomId, roomPass) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
