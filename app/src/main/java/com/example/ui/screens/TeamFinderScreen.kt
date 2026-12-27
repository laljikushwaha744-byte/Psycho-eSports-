package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.data.FreeAgentEntity
import com.example.data.SquadEntity
import com.example.ui.PsychoUiState
import com.example.ui.components.PsychoCard
import com.example.ui.components.PsychoDropdownField
import com.example.ui.components.PsychoOutlinedButton
import com.example.ui.components.PsychoPrimaryButton
import com.example.ui.components.PsychoTextField
import com.example.ui.components.TagPill
import com.example.ui.theme.Borderline
import com.example.ui.theme.CardDark
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.PureWhite
import com.example.ui.theme.ZincMuted

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TeamFinderScreen(
    state: PsychoUiState,
    onSetMode: (String) -> Unit,
    onSetRoleFilter: (String) -> Unit,
    onOpenCreateTeam: () -> Unit,
    onApplySquad: (SquadEntity) -> Unit,
    onInviteAgent: (FreeAgentEntity) -> Unit
) {
    val roles = listOf("All", "IGL", "Rusher", "Sniper", "Supporter", "All Rounder")
    val isSquadMode = state.finderMode == "squads"

    val filteredSquads = state.squads.filter {
        state.finderRoleFilter == "All" || it.neededRoles.contains(state.finderRoleFilter)
    }
    val filteredAgents = state.freeAgents.filter {
        state.finderRoleFilter == "All" || it.role == state.finderRoleFilter
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "TEAM FINDER",
                        style = MaterialTheme.typography.displayMedium,
                        color = PureWhite
                    )
                    Text(
                        text = "Recruit players by role or apply to open Free Fire squads.",
                        style = MaterialTheme.typography.bodySmall,
                        color = ZincMuted
                    )
                }
                PsychoPrimaryButton(
                    text = "Create",
                    onClick = onOpenCreateTeam,
                    modifier = Modifier.testTag("create_team_button"),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = "Create Team",
                            modifier = Modifier.size(18.dp)
                        )
                    }
                )
            }
        }

        // Open Squads vs Free Agents toggle
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    onClick = { onSetMode("squads") },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("finder_tab_squads"),
                    shape = RoundedCornerShape(10.dp),
                    color = if (isSquadMode) PureWhite else CardDark,
                    border = BorderStroke(1.dp, if (isSquadMode) PureWhite else Borderline)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "Open Squads",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isSquadMode) ObsidianBlack else ZincMuted,
                            fontWeight = if (isSquadMode) FontWeight.Bold else FontWeight.Medium
                        )
                    }
                }
                Surface(
                    onClick = { onSetMode("players") },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("finder_tab_players"),
                    shape = RoundedCornerShape(10.dp),
                    color = if (!isSquadMode) PureWhite else CardDark,
                    border = BorderStroke(1.dp, if (!isSquadMode) PureWhite else Borderline)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "Free Agents",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (!isSquadMode) ObsidianBlack else ZincMuted,
                            fontWeight = if (!isSquadMode) FontWeight.Bold else FontWeight.Medium
                        )
                    }
                }
            }
        }

        // Role Filter Pills
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(roles) { role ->
                    val selected = state.finderRoleFilter == role
                    Surface(
                        onClick = { onSetRoleFilter(role) },
                        modifier = Modifier.height(48.dp),
                        shape = RoundedCornerShape(10.dp),
                        color = if (selected) PureWhite else CardDark,
                        border = BorderStroke(1.dp, if (selected) PureWhite else Borderline)
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 14.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = role,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (selected) ObsidianBlack else ZincMuted,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                            )
                        }
                    }
                }
            }
        }

        if (isSquadMode) {
            if (filteredSquads.isEmpty()) {
                item {
                    PsychoCard(contentPadding = 24.dp) {
                        Text(
                            text = "No open squads match your role filter.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ZincMuted
                        )
                    }
                }
            } else {
                items(filteredSquads, key = { it.id }) { squad ->
                    PsychoCard(contentPadding = 16.dp) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = squad.name,
                                            style = MaterialTheme.typography.titleLarge,
                                            color = PureWhite
                                        )
                                        if (squad.verified) {
                                            Icon(
                                                imageVector = Icons.Rounded.Verified,
                                                contentDescription = "Verified squad",
                                                tint = PureWhite,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = "${squad.game} • Captain: ${squad.captain}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = ZincMuted
                                    )
                                }
                                TagPill(text = squad.rankReq)
                            }
                            Text(
                                text = squad.notes,
                                style = MaterialTheme.typography.bodyMedium,
                                color = ZincMuted
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "NEEDS:",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ZincMuted,
                                    modifier = Modifier
                                        .align(Alignment.CenterVertically)
                                        .padding(end = 4.dp)
                                )
                                squad.neededRoles.forEach { role ->
                                    TagPill(text = role)
                                }
                            }
                            if (squad.applied) {
                                PsychoOutlinedButton(
                                    text = "Application Sent ✓",
                                    onClick = {},
                                    enabled = false,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            } else {
                                PsychoPrimaryButton(
                                    text = "Apply to Join",
                                    onClick = { onApplySquad(squad) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("apply_squad_${squad.id}")
                                )
                            }
                        }
                    }
                }
            }
        } else {
            if (filteredAgents.isEmpty()) {
                item {
                    PsychoCard(contentPadding = 24.dp) {
                        Text(
                            text = "No free agents match your filter.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ZincMuted
                        )
                    }
                }
            } else {
                items(filteredAgents, key = { it.id }) { agent ->
                    PsychoCard(contentPadding = 16.dp) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(44.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(PureWhite),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = agent.ign.take(2).uppercase(),
                                            style = MaterialTheme.typography.titleLarge,
                                            color = ObsidianBlack
                                        )
                                    }
                                    Column {
                                        Text(
                                            text = agent.ign,
                                            style = MaterialTheme.typography.titleLarge,
                                            color = PureWhite
                                        )
                                        Text(
                                            text = "${agent.game} • ${agent.role}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = ZincMuted
                                        )
                                    }
                                }
                                TagPill(text = "K/D ${agent.kd}")
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                StatMiniBox(label = "Rank", value = agent.rank, modifier = Modifier.weight(1f))
                                StatMiniBox(label = "Language", value = agent.language, modifier = Modifier.weight(1f))
                            }
                            StatMiniBox(label = "Availability", value = agent.availability, modifier = Modifier.fillMaxWidth())

                            if (agent.invited) {
                                PsychoOutlinedButton(
                                    text = "Invite Sent ✓",
                                    onClick = {},
                                    enabled = false,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            } else {
                                PsychoPrimaryButton(
                                    text = "Invite to Squad",
                                    onClick = { onInviteAgent(agent) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("invite_agent_${agent.id}")
                                )
                            }
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun StatMiniBox(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = ObsidianBlack,
        border = BorderStroke(1.dp, Borderline)
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = ZincMuted
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = PureWhite,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun CreateTeamDialog(
    onDismiss: () -> Unit,
    onCreate: (name: String, game: String, rankReq: String, roles: List<String>, notes: String) -> Unit
) {
    var teamName by remember { mutableStateOf("") }
    var game by remember { mutableStateOf("Free Fire") }
    var minRank by remember { mutableStateOf("Heroic+") }
    var notes by remember { mutableStateOf("") }
    val allRoles = listOf("IGL", "Rusher", "Sniper", "Supporter", "All Rounder")
    val selectedRoles = remember { mutableStateListOf("Rusher") }
    var error by remember { mutableStateOf<String?>(null) }

    Dialog(onDismissRequest = onDismiss) {
        PsychoCard(contentPadding = 20.dp) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "CREATE RECRUITMENT POST",
                            style = MaterialTheme.typography.headlineMedium,
                            color = PureWhite
                        )
                        Text(
                            text = "List your squad and specify exact roles needed.",
                            style = MaterialTheme.typography.bodySmall,
                            color = ZincMuted
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Close modal",
                            tint = ZincMuted
                        )
                    }
                }

                PsychoTextField(
                    value = teamName,
                    onValueChange = { teamName = it; error = null },
                    label = "Team Name",
                    placeholder = "e.g. Psycho Dominators"
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PsychoDropdownField(
                        label = "Game",
                        selected = game,
                        options = listOf("Free Fire"),
                        onSelect = { game = it },
                        modifier = Modifier.weight(1f)
                    )
                    PsychoTextField(
                        value = minRank,
                        onValueChange = { minRank = it },
                        label = "Min. Rank",
                        placeholder = "Heroic+",
                        modifier = Modifier.weight(1f)
                    )
                }

                Text(
                    text = "NEEDED ROLES",
                    style = MaterialTheme.typography.labelSmall,
                    color = ZincMuted
                )
                allRoles.forEach { role ->
                    val checked = selectedRoles.contains(role)
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = ObsidianBlack,
                        border = BorderStroke(1.dp, if (checked) PureWhite else Borderline),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .clickable {
                                if (checked) selectedRoles.remove(role) else selectedRoles.add(role)
                                error = null
                            }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = checked,
                                onCheckedChange = {
                                    if (checked) selectedRoles.remove(role) else selectedRoles.add(role)
                                    error = null
                                },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = PureWhite,
                                    checkmarkColor = ObsidianBlack,
                                    uncheckedColor = ZincMuted
                                )
                            )
                            Text(
                                text = role,
                                style = MaterialTheme.typography.bodyMedium,
                                color = PureWhite
                            )
                        }
                    }
                }

                PsychoTextField(
                    value = notes,
                    onValueChange = { notes = it; error = null },
                    label = "Timing & Notes",
                    placeholder = "Daily scrims 8 PM - 11 PM (Hindi comms)"
                )

                if (error != null) {
                    Text(
                        text = error.orEmpty(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                PsychoPrimaryButton(
                    text = "Post Squad",
                    onClick = {
                        when {
                            teamName.isBlank() -> error = "Enter a team name."
                            selectedRoles.isEmpty() -> error = "Select at least 1 needed role."
                            notes.isBlank() -> error = "Add timing and squad notes."
                            else -> onCreate(teamName, game, minRank, selectedRoles.toList(), notes)
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
