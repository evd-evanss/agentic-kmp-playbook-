package com.example.finpilot

import kotlinx.coroutines.flow.Flow

data class Transaction(val id: String, val description: String, val amountMinor: Long)
data class HomeSnapshot(val balanceMinor: Long, val transactions: List<Transaction>)

sealed interface RefreshResult { data object Success: RefreshResult; data class Failed(val reason: String): RefreshResult }

interface TransactionRepository {
    fun observeHome(): Flow<HomeSnapshot>
    suspend fun refresh(): RefreshResult
}
