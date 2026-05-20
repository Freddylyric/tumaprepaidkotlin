package com.tuma.tumaprepaid.domain.model

data class PrepaidCard(
    val id: String,
    val cardNumber: String,
    val cardHolderName: String,
    val expiryDate: String,
    val balance: Double,
    val currency: String,
    val type: CardType
)

enum class CardType {
    VISA, MASTERCARD
}

data class Transaction(
    val id: String,
    val title: String,
    val amount: Double,
    val currency: String,
    val date: String,
    val status: TransactionStatus,
    val type: TransactionType
)

enum class TransactionStatus {
    SUCCESS, PENDING, FAILED
}

enum class TransactionType {
    LOAD, TRANSFER, WITHDRAWAL
}

data class ExchangeRate(
    val fromCurrency: String,
    val toCurrency: String,
    val rate: Double,
    val trend: Double // positive or negative
)
