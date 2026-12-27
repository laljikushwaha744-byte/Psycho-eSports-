package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "player_profile")
data class PlayerProfileEntity(
    @PrimaryKey val id: Int = 1,
    val ign: String,
    val uid: String,
    val game: String,
    val role: String,
    val rank: String,
    val kd: String,
    val availability: String,
    val language: String
)

@Entity(tableName = "tournaments")
data class TournamentEntity(
    @PrimaryKey val id: String,
    val title: String,
    val game: String,
    val status: String,
    val prizePool: Int,
    val entryFee: String,
    val mapMode: String,
    val dateLabel: String,
    val maxSlots: Int,
    val filledSlots: Int,
    val joined: Boolean,
    val roomId: String,
    val roomPass: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "squads")
data class SquadEntity(
    @PrimaryKey val id: String,
    val name: String,
    val game: String,
    val captain: String,
    val rankReq: String,
    val neededRolesCsv: String,
    val notes: String,
    val verified: Boolean,
    val applied: Boolean,
    val createdAt: Long = System.currentTimeMillis()
) {
    val neededRoles: List<String>
        get() = neededRolesCsv.split(",").map { it.trim() }.filter { it.isNotEmpty() }
}

@Entity(tableName = "free_agents")
data class FreeAgentEntity(
    @PrimaryKey val id: String,
    val ign: String,
    val game: String,
    val role: String,
    val rank: String,
    val kd: String,
    val availability: String,
    val language: String,
    val invited: Boolean
)

@Entity(tableName = "chat_threads")
data class ChatThreadEntity(
    @PrimaryKey val id: String,
    val name: String,
    val avatar: String,
    val type: String,
    val meta: String,
    val sortOrder: Int = 0
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey val id: String,
    val threadId: String,
    val sender: String,
    val text: String,
    val timeLabel: String,
    val isMe: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "wallet")
data class WalletEntity(
    @PrimaryKey val id: Int = 1,
    val balanceCoins: Int
)

@Entity(tableName = "wallet_transactions")
data class WalletTransactionEntity(
    @PrimaryKey val id: String,
    val type: String, // "credit" or "debit"
    val title: String,
    val method: String,
    val amount: Int,
    val status: String, // "Completed" or "Pending"
    val dateLabel: String,
    val timestamp: Long = System.currentTimeMillis()
)
