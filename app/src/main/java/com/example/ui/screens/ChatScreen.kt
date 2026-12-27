package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.ChatMessageEntity
import com.example.ui.PsychoUiState
import com.example.ui.components.TagPill
import com.example.ui.theme.Borderline
import com.example.ui.theme.CardDark
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.ZincDim
import com.example.ui.theme.ZincMuted

@Composable
fun ChatScreen(
    state: PsychoUiState,
    onSelectChat: (String) -> Unit,
    onSendMessage: (String) -> Unit,
    onShareUid: () -> Unit
) {
    var draft by remember { mutableStateOf("") }
    val activeThread = state.chatThreads.find { it.id == state.activeChatId }
        ?: state.chatThreads.firstOrNull()
    val messages = state.chatMessages.filter { it.threadId == activeThread?.id }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size, activeThread?.id) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack)
            .imePadding()
    ) {
        // Horizontal thread switcher
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = SurfaceDark
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "SQUAD COMMS",
                        style = MaterialTheme.typography.headlineMedium,
                        color = PureWhite
                    )
                    TagPill(text = "ONLINE")
                }
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.chatThreads, key = { it.id }) { thread ->
                        val isActive = thread.id == activeThread?.id
                        Surface(
                            onClick = { onSelectChat(thread.id) },
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("chat_thread_${thread.id}"),
                            shape = RoundedCornerShape(10.dp),
                            color = if (isActive) PureWhite else CardDark,
                            border = BorderStroke(1.dp, if (isActive) PureWhite else Borderline)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(if (isActive) ObsidianBlack else Borderline),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = thread.avatar,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = PureWhite
                                    )
                                }
                                Text(
                                    text = thread.name,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (isActive) ObsidianBlack else PureWhite,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
                HorizontalDivider(color = Borderline)
            }
        }

        // Active Thread Header
        if (activeThread != null) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = CardDark
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(PureWhite),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = activeThread.avatar,
                                style = MaterialTheme.typography.titleLarge,
                                color = ObsidianBlack
                            )
                        }
                        Column {
                            Text(
                                text = activeThread.name,
                                style = MaterialTheme.typography.titleMedium,
                                color = PureWhite,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = activeThread.meta,
                                style = MaterialTheme.typography.bodySmall,
                                color = ZincMuted
                            )
                        }
                    }
                    TagPill(text = activeThread.type)
                }
            }
            HorizontalDivider(color = Borderline)
        }

        // Messages List
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (messages.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No messages yet. Say hi to your squad!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ZincMuted
                        )
                    }
                }
            } else {
                items(messages, key = { it.id }) { msg ->
                    ChatBubble(message = msg)
                }
            }
        }

        // Quick-reply chips
        HorizontalDivider(color = Borderline.copy(alpha = 0.6f))
        Surface(color = SurfaceDark, modifier = Modifier.fillMaxWidth()) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                item {
                    Text(
                        text = "QUICK:",
                        style = MaterialTheme.typography.labelSmall,
                        color = ZincDim
                    )
                }
                item {
                    QuickReplyChip("Ready?") {
                        onSendMessage("Ready? Custom room starts in 5 mins.")
                    }
                }
                item {
                    QuickReplyChip("Share UID", onClick = onShareUid)
                }
                item {
                    QuickReplyChip("Room Created") {
                        onSendMessage("Room Created! Check Tournaments tab for ID/Pass.")
                    }
                }
                item {
                    QuickReplyChip("GGWP") {
                        onSendMessage("GGWP squad! Next scrim at 9 PM.")
                    }
                }
            }
        }

        // Message Composer Bar
        HorizontalDivider(color = Borderline)
        Surface(color = CardDark, modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = draft,
                    onValueChange = { draft = it },
                    placeholder = {
                        Text(
                            text = "Type a message...",
                            color = ZincDim,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    textStyle = MaterialTheme.typography.bodyLarge.copy(color = PureWhite),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = ObsidianBlack,
                        unfocusedContainerColor = ObsidianBlack,
                        focusedBorderColor = PureWhite,
                        unfocusedBorderColor = Borderline,
                        cursorColor = PureWhite
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("chat_message_input")
                )
                Surface(
                    onClick = {
                        if (draft.isNotBlank()) {
                            onSendMessage(draft)
                            draft = ""
                        }
                    },
                    modifier = Modifier
                        .height(52.dp)
                        .width(56.dp)
                        .testTag("chat_send_button"),
                    shape = RoundedCornerShape(10.dp),
                    color = PureWhite
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Send,
                            contentDescription = "Send message",
                            tint = ObsidianBlack,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChatBubble(message: ChatMessageEntity) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (message.isMe) Alignment.End else Alignment.Start
    ) {
        Text(
            text = "${if (message.isMe) "You" else message.sender} • ${message.timeLabel}",
            style = MaterialTheme.typography.labelSmall,
            color = ZincDim,
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
        )
        Surface(
            shape = RoundedCornerShape(
                topStart = 12.dp,
                topEnd = 12.dp,
                bottomStart = if (message.isMe) 12.dp else 4.dp,
                bottomEnd = if (message.isMe) 4.dp else 12.dp
            ),
            color = if (message.isMe) PureWhite else CardDark,
            border = if (message.isMe) null else BorderStroke(1.dp, Borderline),
            modifier = Modifier.widthIn(max = 300.dp)
        ) {
            Text(
                text = message.text,
                style = MaterialTheme.typography.bodyLarge,
                color = if (message.isMe) ObsidianBlack else PureWhite,
                fontWeight = if (message.isMe) FontWeight.Medium else FontWeight.Normal,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
            )
        }
    }
}

@Composable
private fun QuickReplyChip(label: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = ObsidianBlack,
        border = BorderStroke(1.dp, Borderline),
        modifier = Modifier.height(48.dp)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = PureWhite
            )
        }
    }
}
