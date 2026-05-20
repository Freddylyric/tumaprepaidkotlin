package com.tuma.tumaprepaid.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuma.tumaprepaid.domain.model.*
import com.tuma.tumaprepaid.presentation.viewmodel.DashboardViewModel
import com.tuma.tumaprepaid.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionHistoryScreen(viewModel: DashboardViewModel, onBackClick: () -> Unit) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "Successful", "Pending")

    val filteredTransactions = when (selectedFilter) {
        "Successful" -> uiState.recentActivity.filter { it.status == TransactionStatus.SUCCESS }
        "Pending" -> uiState.recentActivity.filter { it.status == TransactionStatus.PENDING }
        else -> uiState.recentActivity
    }

    Scaffold(
        containerColor = TumaWhite,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Your History",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = TumaBlack
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TumaBlack)
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Search, contentDescription = "Search", tint = TumaBlack)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = TumaWhite)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            item {
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    Text(
                        text = "History",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = TumaBlack
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Track your cross-border money movements and wallet loads.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TumaGray,
                        lineHeight = 18.sp
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    // Filter tabs
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        filters.forEach { filter ->
                            FilterChip(
                                text = filter,
                                isSelected = selectedFilter == filter,
                                onClick = { selectedFilter = filter }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }

            val grouped = filteredTransactions.groupBy { it.date.split(",")[0] }
            grouped.forEach { (date, transactions) ->
                item {
                    Text(
                        text = date.uppercase(),
                        style = MaterialTheme.typography.labelMedium,
                        color = TumaGray,
                        letterSpacing = 1.sp,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                    )
                }
                items(transactions) { transaction ->
                    HistoryTransactionItem(
                        transaction = transaction,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 20.dp),
                        color = TumaDivider,
                        thickness = 0.5.dp
                    )
                }
                item { Spacer(modifier = Modifier.height(8.dp)) }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun FilterChip(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (isSelected) TumaBlack else TumaLightGray)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Medium,
            color = if (isSelected) TumaWhite else TumaGray
        )
    }
}

@Composable
private fun HistoryTransactionItem(transaction: Transaction, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icon
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(
                    when (transaction.type) {
                        TransactionType.LOAD -> TumaBlueLight
                        TransactionType.TRANSFER -> TumaGreenLight
                        TransactionType.WITHDRAWAL -> TumaRedLight
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = when (transaction.type) {
                    TransactionType.LOAD -> Icons.Default.AccountBalanceWallet
                    TransactionType.TRANSFER -> Icons.Default.SwapHoriz
                    TransactionType.WITHDRAWAL -> Icons.Default.CallMade
                },
                contentDescription = null,
                tint = when (transaction.type) {
                    TransactionType.LOAD -> TumaBlue
                    TransactionType.TRANSFER -> TumaGreen
                    TransactionType.WITHDRAWAL -> TumaRed
                },
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = transaction.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = TumaBlack
            )
            Spacer(modifier = Modifier.height(4.dp))
            // Source chip
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                SourceChip(text = "M-Pesa")
                if (transaction.type == TransactionType.LOAD) {
                    SourceChip(text = "VISA Prepaid ****4241")
                }
            }
        }

        Spacer(modifier = Modifier.width(8.dp))

        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = when (transaction.type) {
                    TransactionType.WITHDRAWAL -> "-${transaction.currency} ${String.format("%.2f", transaction.amount)}"
                    else -> "+${transaction.currency} ${String.format("%.2f", transaction.amount)}"
                },
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = when (transaction.type) {
                    TransactionType.WITHDRAWAL -> TumaRed
                    else -> TumaBlack
                }
            )
            Spacer(modifier = Modifier.height(4.dp))
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        when (transaction.status) {
                            TransactionStatus.SUCCESS -> TumaGreenLight
                            TransactionStatus.PENDING -> TumaOrangeLight
                            TransactionStatus.FAILED -> TumaRedLight
                        }
                    )
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            ) {
                Text(
                    text = when (transaction.status) {
                        TransactionStatus.SUCCESS -> "Success"
                        TransactionStatus.PENDING -> "Pending"
                        TransactionStatus.FAILED -> "Failed"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = when (transaction.status) {
                        TransactionStatus.SUCCESS -> TumaGreen
                        TransactionStatus.PENDING -> TumaOrange
                        TransactionStatus.FAILED -> TumaRed
                    }
                )
            }
        }
    }
}

@Composable
private fun SourceChip(text: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(TumaLightGray)
            .padding(horizontal = 6.dp, vertical = 2.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = TumaGray,
            fontSize = 9.sp
        )
    }
}
