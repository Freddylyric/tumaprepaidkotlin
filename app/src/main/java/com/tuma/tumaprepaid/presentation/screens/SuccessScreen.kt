package com.tuma.tumaprepaid.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuma.tumaprepaid.presentation.components.TumaButton
import com.tuma.tumaprepaid.presentation.components.TumaOutlineButton
import com.tuma.tumaprepaid.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuccessScreen(
    title: String,
    message: String,
    buttonText: String = "Done",
    onDoneClick: () -> Unit
) {
    val isCardLoaded = title.contains("Loaded", ignoreCase = true) ||
            title.contains("M-Pesa", ignoreCase = true)
    val isCardAdded = title.contains("Added", ignoreCase = true)

    Scaffold(
        containerColor = TumaWhite,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (isCardLoaded) "Pay with M-Pesa" else "Add Card",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = TumaBlack
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onDoneClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TumaBlack)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = TumaWhite)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Success icon
            Box(
                modifier = Modifier
                    .size(88.dp)
                    .clip(CircleShape)
                    .background(TumaBlue),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Success",
                    tint = TumaWhite,
                    modifier = Modifier.size(48.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                color = TumaBlack
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = TumaGray,
                textAlign = TextAlign.Center,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            if (isCardAdded) {
                // Card preview for "Card Added" flow
                CardAddedPreview()
            } else {
                // Full receipt for transaction flows
                TransactionReceipt()
            }

            Spacer(modifier = Modifier.height(28.dp))

            if (isCardLoaded || !isCardAdded) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TumaOutlineButton(
                        text = "View Receipt",
                        onClick = {},
                        modifier = Modifier.weight(1f)
                    )
                    TumaButton(
                        text = buttonText,
                        onClick = onDoneClick,
                        modifier = Modifier.weight(1f)
                    )
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TumaOutlineButton(
                        text = "View Cards",
                        onClick = {},
                        modifier = Modifier.weight(1f)
                    )
                    TumaButton(
                        text = buttonText,
                        onClick = onDoneClick,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            TextButton(onClick = onDoneClick) {
                Icon(
                    Icons.Default.Refresh,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = TumaGray
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Repeat Transaction",
                    color = TumaGray,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun CardAddedPreview() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(170.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(CardDark, Color(0xFF2C2C3E))
                )
            )
            .padding(20.dp)
    ) {
        Text(
            text = "VISA",
            color = TumaWhite,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 18.sp,
            letterSpacing = 2.sp,
            modifier = Modifier.align(Alignment.TopEnd)
        )
        Text(
            text = "**** **** **** 4412",
            color = TumaWhite,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            letterSpacing = 2.sp,
            modifier = Modifier.align(Alignment.Center)
        )
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("CARDHOLDER", color = TumaWhite.copy(0.6f), fontSize = 8.sp, letterSpacing = 1.sp)
                Text("Johnathan Doe", color = TumaWhite, fontWeight = FontWeight.Medium, fontSize = 12.sp)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("EXPIRES", color = TumaWhite.copy(0.6f), fontSize = 8.sp, letterSpacing = 1.sp)
                Text("MM/YY", color = TumaWhite, fontWeight = FontWeight.Medium, fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun TransactionReceipt() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = TumaSurface),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            // Total amount
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "TOTAL AMOUNT",
                    style = MaterialTheme.typography.labelSmall,
                    color = TumaGray,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = "$ 1,110.25",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = TumaBlack
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "USD",
                        style = MaterialTheme.typography.bodySmall,
                        color = TumaGray,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }
                Text(
                    text = "KES 14,250",
                    style = MaterialTheme.typography.bodySmall,
                    color = TumaGray
                )
            }

            HorizontalDivider(color = TumaDivider, modifier = Modifier.padding(vertical = 16.dp))

            ReceiptRow(label = "SOURCE", value = "MasterCard")
            Spacer(modifier = Modifier.height(12.dp))
            ReceiptRow(label = "TARGET", value = "Visa Prepaid ****9012")

            HorizontalDivider(color = TumaDivider, modifier = Modifier.padding(vertical = 16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "REFERENCE NUMBER",
                        style = MaterialTheme.typography.labelSmall,
                        color = TumaGray,
                        letterSpacing = 0.5.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "1Xz-8023-4560-9921",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = TumaBlack
                    )
                }
                IconButton(onClick = {}) {
                    Icon(
                        Icons.Default.ContentCopy,
                        contentDescription = "Copy",
                        tint = TumaBlue,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "TIMESTAMP",
                        style = MaterialTheme.typography.labelSmall,
                        color = TumaGray,
                        letterSpacing = 0.5.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Oct 24, 2023 · 14:42 PM",
                        style = MaterialTheme.typography.bodySmall,
                        color = TumaBlack
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(TumaGreenLight)
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "COMPLETED",
                        style = MaterialTheme.typography.labelSmall,
                        color = TumaGreen,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun ReceiptRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = TumaGray,
            letterSpacing = 0.5.sp
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(TumaBlue)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold,
                color = TumaBlack
            )
        }
    }
}
