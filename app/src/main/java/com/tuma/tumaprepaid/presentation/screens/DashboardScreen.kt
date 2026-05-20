package com.tuma.tumaprepaid.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuma.tumaprepaid.domain.model.*
import com.tuma.tumaprepaid.presentation.components.TumaStatusBadge
import com.tuma.tumaprepaid.presentation.viewmodel.DashboardViewModel
import com.tuma.tumaprepaid.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel,
    onAddCardClick: () -> Unit,
    onLoadCardClick: () -> Unit,
    onSeeAllActivityClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedNavIndex by remember { mutableStateOf(0) }

    Scaffold(
        containerColor = TumaWhite,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = TumaWhite
                ),
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Avatar
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFFF8A65)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "A",
                                color = TumaWhite,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Hi, Alice",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = TumaBlack,
                                fontSize = 18.sp
                            )
                            Text(
                                text = "Nice to see you again",
                                style = MaterialTheme.typography.bodySmall,
                                color = TumaGray,
                                fontWeight = FontWeight.Medium,
                                fontSize = 13.sp
                            )
                        }
                    }
                },
                actions = {
                    IconButton(
                        onClick = {},
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(TumaSurface)
                    ) {
                        Icon(
                            Icons.Filled.Apps,
                            contentDescription = "Menu",
                            tint = TumaBlack,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    IconButton(
                        onClick = {},
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(TumaSurface)
                    ) {
                        Icon(
                            Icons.Filled.NotificationsNone,
                            contentDescription = "Notifications",
                            tint = TumaBlack,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            )
        },
        bottomBar = {
            DashboardBottomNav(
                selectedIndex = selectedNavIndex,
                onIndexSelected = { selectedNavIndex = it }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            item {
                Spacer(modifier = Modifier.height(12.dp))
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    Text(
                        text = "Your Cards",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = TumaBlack,
                        letterSpacing = (-0.5).sp
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.cards) { card ->
                        DashboardCardItem(card = card, isActive = card == uiState.cards.firstOrNull())
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
                QuickActionsRow(
                    onAddCardClick = onAddCardClick,
                    onLoadCardClick = onLoadCardClick
                )
                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                ExchangeRateCard(rates = uiState.exchangeRates)
                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Recent Activity",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = TumaBlack
                    )
                    TextButton(onClick = onSeeAllActivityClick) {
                        Text(
                            "See All",
                            color = TumaBlue,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            items(uiState.recentActivity) { transaction ->
                DashboardTransactionItem(
                    transaction = transaction,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    color = TumaDivider,
                    thickness = 0.5.dp
                )
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
fun DashboardCardItem(card: PrepaidCard, isActive: Boolean) {
    val isVisa = card.type == CardType.VISA
    Box(
        modifier = Modifier
            .width(170.dp)
            .wrapContentHeight()
    ) {
        // Card
        Box(
            modifier = Modifier
                .width(160.dp)
                .height(100.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(
                    if (isVisa)
                        Brush.linearGradient(listOf(CardBlueGradientStart, CardBlueGradientEnd))
                    else
                        Brush.linearGradient(listOf(CardDark, Color(0xFF2C2C3E)))
                )
                .padding(14.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(TumaWhite.copy(alpha = 0.2f))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = card.currency,
                            color = TumaWhite,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        )
                    }
                    if (isVisa) {
                        Text(
                            text = "VISA",
                            color = TumaWhite,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 13.sp,
                            letterSpacing = 1.sp
                        )
                    } else {
                        Row {
                            Box(
                                modifier = Modifier
                                    .size(18.dp)
                                    .clip(CircleShape)
                                    .background(TumaOrange)
                            )
                            Box(
                                modifier = Modifier
                                    .size(18.dp)
                                    .offset(x = (-6).dp)
                                    .clip(CircleShape)
                                    .background(TumaRed.copy(alpha = 0.85f))
                            )
                        }
                    }
                }
                Column {
                    Text(
                        text = card.cardNumber,
                        color = TumaWhite.copy(alpha = 0.75f),
                        fontSize = 12.sp,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "${card.currency} ${String.format("%.2f", card.balance)}",
                        color = TumaWhite,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
            }
        }

        // Active indicator ring
        if (isActive) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = (-4).dp, y = (-4).dp)
                    .size(16.dp)
                    .clip(CircleShape)
                    .background(TumaGreen)
                    .border(2.dp, TumaWhite, CircleShape)
            )
        }
    }
}

@Composable
fun QuickActionsRow(onAddCardClick: () -> Unit, onLoadCardClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        QuickActionButton(label = "ADD CARD", icon = Icons.Default.AddCard, onClick = onAddCardClick)
        QuickActionButton(label = "LOAD CARD", icon = Icons.Default.AccountBalanceWallet, onClick = onLoadCardClick)
        QuickActionButton(label = "SEND MONEY", icon = Icons.Default.Send, onClick = {})
    }
}

@Composable
fun QuickActionButton(label: String, icon: ImageVector, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(TumaLightGray),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = TumaBlack,
                modifier = Modifier.size(24.dp)
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = TumaGray,
            letterSpacing = 0.3.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun ExchangeRateCard(rates: List<com.tuma.tumaprepaid.domain.model.ExchangeRate>) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = TumaSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Live Exchange Rates",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = TumaBlack
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(TumaGreenLight)
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = "Market Open",
                        style = MaterialTheme.typography.labelSmall,
                        color = TumaGreen,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                rates.forEach { rate ->
                    Column {
                        Text(
                            text = "1 ${rate.fromCurrency}",
                            style = MaterialTheme.typography.labelSmall,
                            color = TumaGray
                        )
                        Text(
                            text = "${rate.rate} KES",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = TumaBlack
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (rate.trend >= 0) Icons.Default.TrendingUp else Icons.Default.TrendingDown,
                                contentDescription = null,
                                tint = if (rate.trend >= 0) TumaGreen else TumaRed,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            Text(
                                text = if (rate.trend >= 0) "+${rate.trend}%" else "${rate.trend}%",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (rate.trend >= 0) TumaGreen else TumaRed,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DashboardTransactionItem(transaction: Transaction, modifier: Modifier = Modifier) {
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
            Text(
                text = transaction.date,
                style = MaterialTheme.typography.bodySmall,
                color = TumaGray
            )
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = when (transaction.type) {
                    TransactionType.LOAD, TransactionType.TRANSFER -> "+${transaction.currency} ${String.format("%.2f", transaction.amount)}"
                    TransactionType.WITHDRAWAL -> "-${transaction.currency} ${String.format("%.2f", transaction.amount)}"
                },
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = when (transaction.type) {
                    TransactionType.WITHDRAWAL -> TumaRed
                    else -> TumaBlack
                }
            )
            Spacer(modifier = Modifier.height(3.dp))
            TumaStatusBadge(
                text = transaction.status.name.lowercase().replaceFirstChar { it.uppercase() },
                color = when (transaction.status) {
                    TransactionStatus.SUCCESS -> TumaGreen
                    TransactionStatus.PENDING -> TumaOrange
                    TransactionStatus.FAILED -> TumaRed
                },
                backgroundColor = when (transaction.status) {
                    TransactionStatus.SUCCESS -> TumaGreenLight
                    TransactionStatus.PENDING -> TumaOrangeLight
                    TransactionStatus.FAILED -> TumaRedLight
                }
            )
        }
    }
}

@Composable
fun DashboardBottomNav(selectedIndex: Int, onIndexSelected: (Int) -> Unit) {
    NavigationBar(
        containerColor = TumaWhite,
        tonalElevation = 0.dp,
        modifier = Modifier.border(
            width = 0.5.dp,
            color = TumaDivider,
            shape = RoundedCornerShape(topStart = 0.dp, topEnd = 0.dp)
        )
    ) {
        NavigationBarItem(
            selected = selectedIndex == 0,
            onClick = { onIndexSelected(0) },
            icon = {
                Icon(imageVector = Icons.Filled.AccountBalanceWallet, contentDescription = "Wallet")
            },
            label = { Text("Wallet", style = MaterialTheme.typography.labelSmall) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = TumaBlue,
                selectedTextColor = TumaBlue,
                indicatorColor = TumaBlueLight,
                unselectedIconColor = TumaGrayMid,
                unselectedTextColor = TumaGrayMid
            )
        )
        NavigationBarItem(
            selected = selectedIndex == 1,
            onClick = { onIndexSelected(1) },
            icon = {
                Icon(imageVector = Icons.Filled.CompareArrows, contentDescription = "Transfer")
            },
            label = { Text("Transfer", style = MaterialTheme.typography.labelSmall) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = TumaBlue,
                selectedTextColor = TumaBlue,
                indicatorColor = TumaBlueLight,
                unselectedIconColor = TumaGrayMid,
                unselectedTextColor = TumaGrayMid
            )
        )
        NavigationBarItem(
            selected = selectedIndex == 2,
            onClick = { onIndexSelected(2) },
            icon = {
                Icon(imageVector = Icons.Filled.Person, contentDescription = "Account")
            },
            label = { Text("Account", style = MaterialTheme.typography.labelSmall) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = TumaBlue,
                selectedTextColor = TumaBlue,
                indicatorColor = TumaBlueLight,
                unselectedIconColor = TumaGrayMid,
                unselectedTextColor = TumaGrayMid
            )
        )
    }
}
