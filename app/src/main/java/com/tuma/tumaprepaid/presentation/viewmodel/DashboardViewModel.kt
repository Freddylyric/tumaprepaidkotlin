package com.tuma.tumaprepaid.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.tuma.tumaprepaid.domain.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class DashboardUiState(
    val cards: List<PrepaidCard> = emptyList(),
    val exchangeRates: List<ExchangeRate> = emptyList(),
    val recentActivity: List<Transaction> = emptyList()
)

class DashboardViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState

    init {
        loadDummyData()
    }

    private fun loadDummyData() {
        val dummyCards = listOf(
            PrepaidCard("1", "**** 4412", "Alice Kamau", "09/27", 1250.00, "GBP", CardType.VISA),
            PrepaidCard("2", "**** 4412", "Alice Kamau", "12/26", 450.25, "USD", CardType.MASTERCARD)
        )

        val dummyRates = listOf(
            ExchangeRate("USD", "KES", 132.45, 1.2),
            ExchangeRate("GBP", "KES", 168.10, -0.5)
        )

        val dummyTransactions = listOf(
            Transaction(
                "1", "Card to Card", 1999.00, "USD",
                "Today, Oct 24, 10:45 AM", TransactionStatus.SUCCESS, TransactionType.WITHDRAWAL
            ),
            Transaction(
                "2", "Transfer from M-Pesa", 450.00, "USD",
                "Today, Oct 24, 09:20 AM", TransactionStatus.SUCCESS, TransactionType.TRANSFER
            ),
            Transaction(
                "3", "Transfer from M-Pesa", 120.00, "GBP",
                "Yesterday, Oct 23, 3:20 PM", TransactionStatus.PENDING, TransactionType.TRANSFER
            ),
            Transaction(
                "4", "USD Wallet Load", 75.50, "USD",
                "Yesterday, Oct 23, 11:00 AM", TransactionStatus.SUCCESS, TransactionType.LOAD
            ),
            Transaction(
                "5", "USD Wallet Load", 2000.00, "USD",
                "Yesterday, Oct 23, 08:30 AM", TransactionStatus.SUCCESS, TransactionType.LOAD
            )
        )

        _uiState.value = DashboardUiState(
            cards = dummyCards,
            exchangeRates = dummyRates,
            recentActivity = dummyTransactions
        )
    }
}
