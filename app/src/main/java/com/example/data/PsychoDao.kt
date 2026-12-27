package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PsychoDao {
    // Profile
    @Query("SELECT * FROM player_profile WHERE id = 1")
    fun observeProfile(): Flow<PlayerProfileEntity?>

    @Query("SELECT * FROM player_profile WHERE id = 1")
    suspend fun getProfileOnce(): PlayerProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: PlayerProfileEntity)

    // Tournaments
    @Query("SELECT * FROM tournaments ORDER BY createdAt DESC")
    fun observeTournaments(): Flow<List<TournamentEntity>>

    @Query("SELECT COUNT(*) FROM tournaments")
    suspend fun countTournaments(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTournament(tournament: TournamentEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTournaments(tournaments: List<TournamentEntity>)

    @Query("DELETE FROM tournaments WHERE id = :id")
    suspend fun deleteTournamentById(id: String)

    // Squads
    @Query("SELECT * FROM squads ORDER BY createdAt DESC")
    fun observeSquads(): Flow<List<SquadEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSquad(squad: SquadEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSquads(squads: List<SquadEntity>)

    @Query("DELETE FROM squads WHERE id = :id")
    suspend fun deleteSquadById(id: String)

    // Free Agents
    @Query("SELECT * FROM free_agents ORDER BY ign ASC")
    fun observeFreeAgents(): Flow<List<FreeAgentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertFreeAgent(agent: FreeAgentEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertFreeAgents(agents: List<FreeAgentEntity>)

    // Chats
    @Query("SELECT * FROM chat_threads ORDER BY sortOrder ASC")
    fun observeChatThreads(): Flow<List<ChatThreadEntity>>

    @Query("SELECT * FROM chat_messages ORDER BY timestamp ASC")
    fun observeChatMessages(): Flow<List<ChatMessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertChatThreads(threads: List<ChatThreadEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChatMessage(message: ChatMessageEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChatMessages(messages: List<ChatMessageEntity>)

    // Wallet
    @Query("SELECT * FROM wallet WHERE id = 1")
    fun observeWallet(): Flow<WalletEntity?>

    @Query("SELECT * FROM wallet WHERE id = 1")
    suspend fun getWalletOnce(): WalletEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertWallet(wallet: WalletEntity)

    @Query("SELECT * FROM wallet_transactions ORDER BY timestamp DESC")
    fun observeTransactions(): Flow<List<WalletTransactionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: WalletTransactionEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransactions(transactions: List<WalletTransactionEntity>)
}
