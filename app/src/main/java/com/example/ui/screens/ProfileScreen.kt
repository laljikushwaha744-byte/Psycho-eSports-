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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PlayerProfileEntity
import com.example.ui.AppTab
import com.example.ui.PsychoUiState
import com.example.ui.components.PsychoCard
import com.example.ui.components.PsychoDropdownField
import com.example.ui.components.PsychoOutlinedButton
import com.example.ui.components.PsychoPrimaryButton
import com.example.ui.components.PsychoTextField
import com.example.ui.components.TagPill
import com.example.ui.theme.Borderline
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RajdhaniFontFamily
import com.example.ui.theme.ZincMuted

@Composable
fun ProfileScreen(
    state: PsychoUiState,
    onSaveProfile: (PlayerProfileEntity) -> Unit,
    onOpenAdmin: () -> Unit,
    onLogout: () -> Unit,
    onCopied: (String) -> Unit
) {
    val clipboard = LocalClipboardManager.current
    val p = state.profile

    var ign by remember(p.ign) { mutableStateOf(p.ign) }
    var uid by remember(p.uid) { mutableStateOf(p.uid) }
    var game by remember(p.game) { mutableStateOf(p.game) }
    var role by remember(p.role) { mutableStateOf(p.role) }
    var rank by remember(p.rank) { mutableStateOf(p.rank) }
    var kd by remember(p.kd) { mutableStateOf(p.kd) }
    var availability by remember(p.availability) { mutableStateOf(p.availability) }
    var language by remember(p.language) { mutableStateOf(p.language) }

    LaunchedEffect(p) {
        ign = p.ign
        uid = p.uid
        game = p.game
        role = p.role
        rank = p.rank
        kd = p.kd
        availability = p.availability
        language = p.language
    }

    val roles = listOf("IGL", "Rusher", "Sniper", "Supporter", "All Rounder")
    val times = listOf("Morning (8AM - 12PM)", "Evening (6PM - 11PM)", "Night (10PM - 3AM)")
    val languages = listOf("Hindi", "English", "Hindi / English")
    val initials = ign.ifBlank { "PS" }.take(2).uppercase()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                Text(
                    text = "PLAYER PROFILE",
                    style = MaterialTheme.typography.displayMedium,
                    color = PureWhite
                )
                Text(
                    text = "Configure your competitive identity for matchmaking and tournaments.",
                    style = MaterialTheme.typography.bodySmall,
                    color = ZincMuted
                )
            }
        }

        // Live Esports Identity Preview Card
        item {
            PsychoCard(contentPadding = 18.dp, borderColor = PureWhite.copy(alpha = 0.2f)) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(62.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(PureWhite),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = initials,
                                fontFamily = RajdhaniFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 28.sp,
                                color = ObsidianBlack
                            )
                        }
                        TagPill(text = game)
                    }

                    Column {
                        Text(
                            text = ign.ifBlank { "Player" },
                            style = MaterialTheme.typography.headlineLarge,
                            color = PureWhite
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "UID: $uid",
                                style = MaterialTheme.typography.bodySmall,
                                fontFamily = JetBrainsMonoFontFamily,
                                color = ZincMuted
                            )
                            IconButton(
                                onClick = {
                                    clipboard.setText(AnnotatedString(uid))
                                    onCopied("Copied UID: $uid")
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.ContentCopy,
                                    contentDescription = "Copy UID",
                                    tint = ZincMuted,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ProfileStatTile("Role", role, Modifier.weight(1f))
                        ProfileStatTile("K/D Ratio", kd, Modifier.weight(1f))
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ProfileStatTile("Current Rank", rank, Modifier.weight(1f))
                        ProfileStatTile("Language", language, Modifier.weight(1f))
                    }

                    HorizontalDivider(color = Borderline)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Availability",
                            style = MaterialTheme.typography.bodySmall,
                            color = ZincMuted
                        )
                        Text(
                            text = availability,
                            style = MaterialTheme.typography.bodySmall,
                            color = PureWhite,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }

        // Edit Profile Form
        item {
            PsychoCard(contentPadding = 18.dp) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = "EDIT IDENTITY",
                        style = MaterialTheme.typography.titleLarge,
                        color = PureWhite
                    )
                    PsychoTextField(
                        value = ign,
                        onValueChange = { ign = it },
                        label = "In-Game Name (IGN)",
                        placeholder = "Psycho_Viper",
                        modifier = Modifier.testTag("profile_ign_input")
                    )
                    PsychoTextField(
                        value = uid,
                        onValueChange = { uid = it },
                        label = "In-Game UID",
                        placeholder = "5182930412",
                        mono = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.testTag("profile_uid_input")
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        PsychoDropdownField(
                            label = "Main Game",
                            selected = game,
                            options = listOf("Free Fire"),
                            onSelect = { game = it },
                            modifier = Modifier.weight(1f)
                        )
                        PsychoDropdownField(
                            label = "Role",
                            selected = role,
                            options = roles,
                            onSelect = { role = it },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        PsychoTextField(
                            value = rank,
                            onValueChange = { rank = it },
                            label = "Current Rank",
                            placeholder = "Heroic / Grandmaster",
                            modifier = Modifier.weight(1f)
                        )
                        PsychoTextField(
                            value = kd,
                            onValueChange = { kd = it },
                            label = "K/D Ratio",
                            placeholder = "5.40",
                            mono = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            modifier = Modifier.weight(1f)
                        )
                    }
                    PsychoDropdownField(
                        label = "Availability Time",
                        selected = availability,
                        options = times,
                        onSelect = { availability = it }
                    )
                    PsychoDropdownField(
                        label = "Language",
                        selected = language,
                        options = languages,
                        onSelect = { language = it }
                    )
                    PsychoPrimaryButton(
                        text = "Save Profile",
                        onClick = {
                            if (ign.isNotBlank() && uid.isNotBlank()) {
                                onSaveProfile(
                                    PlayerProfileEntity(
                                        id = 1,
                                        ign = ign.trim(),
                                        uid = uid.trim(),
                                        game = game,
                                        role = role,
                                        rank = rank.trim().ifBlank { "Heroic" },
                                        kd = kd.trim().ifBlank { "1.00" },
                                        availability = availability,
                                        language = language
                                    )
                                )
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp)
                            .testTag("profile_save_button")
                    )
                }
            }
        }

        // Quick Actions: Admin Panel & Logout
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                PsychoOutlinedButton(
                    text = "Admin Panel",
                    onClick = onOpenAdmin,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("profile_open_admin_button"),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.AdminPanelSettings,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                )
                PsychoOutlinedButton(
                    text = "Logout",
                    onClick = onLogout,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("profile_logout_button"),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Logout,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                )
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun ProfileStatTile(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = ObsidianBlack,
        border = BorderStroke(1.dp, Borderline)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = ZincMuted
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = PureWhite
            )
        }
    }
}
