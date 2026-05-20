package com.tuma.tumaprepaid.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuma.tumaprepaid.presentation.components.TumaButton
import com.tuma.tumaprepaid.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopUpScreen(onBackClick: () -> Unit, onContinueClick: (Double) -> Unit) {
    var amount by remember { mutableStateOf("14,250.00") }
    val recipientName = "Alice Kamau"
    val exchangeRate = "1 USD × 1.12 M-REG"
    val syncFee = "FREE"
    val networkCost = "KES 90.00"
    val totalKes = 150450.00

    Scaffold(
        containerColor = TumaWhite,
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = TumaBlack
                        )
                    }
                },
                actions = {
                    Row(
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(TumaOrangeLight)
                            .padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Warning,
                            contentDescription = null,
                            tint = TumaOrange,
                            modifier = Modifier.size(12.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "NOTICE! EXPIRES IN 01 Oct",
                            style = MaterialTheme.typography.labelSmall,
                            color = TumaOrange,
                            fontWeight = FontWeight.SemiBold
                        )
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
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // Exchange rate chip
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(TumaBlueLight)
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "3 KES × $exchangeRate",
                    style = MaterialTheme.typography.labelMedium,
                    color = TumaBlue,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // YOU SEND label
            Text(
                text = "YOU SEND",
                style = MaterialTheme.typography.labelMedium,
                color = TumaGray,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Amount input row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "KES",
                    style = MaterialTheme.typography.titleLarge,
                    color = TumaGray,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(end = 8.dp)
                )
                BasicTextField(
                    value = amount,
                    onValueChange = { amount = it },
                    textStyle = MaterialTheme.typography.headlineLarge.copy(
                        color = TumaBlack,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 40.sp
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.weight(1f),
                    cursorBrush = SolidColor(TumaBlue),
                    decorationBox = { innerTextField ->
                        if (amount.isEmpty()) {
                            Text(
                                text = "0.00",
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    color = TumaLightGray,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 40.sp
                                )
                            )
                        }
                        innerTextField()
                    }
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            HorizontalDivider(color = TumaDivider, thickness = 1.dp)

            Spacer(modifier = Modifier.height(24.dp))

            // RECIPIENT NAME
            Text(
                text = "RECIPIENT NAME",
                style = MaterialTheme.typography.labelMedium,
                color = TumaGray,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(TumaLightGray)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = recipientName,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    color = TumaBlack
                )
                Icon(
                    Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = TumaGray
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Purpose chips
            Text(
                text = "SENDING PURPOSE",
                style = MaterialTheme.typography.labelMedium,
                color = TumaGray,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(10.dp))

            PurposeChip(text = "I'm travelling abroad", isSelected = true)
            Spacer(modifier = Modifier.height(8.dp))
            PurposeChip(text = "I'm supporting family abroad", isSelected = false)
            Spacer(modifier = Modifier.height(8.dp))
            PurposeChip(text = "I already have a prepaid card", isSelected = false)

            Spacer(modifier = Modifier.height(28.dp))

            // Summary card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = TumaSurface),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Summary",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = TumaBlack
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    SummaryRow("Exchange Rate", "3 KES × 1.12 M-REG")
                    SummaryRow("Sync Fee", syncFee, valueColor = TumaGreen)
                    SummaryRow("Network Cost", networkCost)
                    HorizontalDivider(color = TumaDivider, modifier = Modifier.padding(vertical = 8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Total to Pay",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = TumaBlack
                        )
                        Text(
                            text = "KES ${String.format("%,.2f", totalKes)}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = TumaBlue
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            TumaButton(
                text = "Continue",
                onClick = { amount.replace(",", "").toDoubleOrNull()?.let { onContinueClick(it) } },
                enabled = amount.isNotEmpty()
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun PurposeChip(text: String, isSelected: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .then(
                if (isSelected)
                    Modifier.background(TumaBlueLight).border(1.5.dp, TumaBlue, RoundedCornerShape(12.dp))
                else
                    Modifier.background(TumaLightGray)
            )
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .clickable {},
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(18.dp)
                .clip(RoundedCornerShape(9.dp))
                .border(
                    2.dp,
                    if (isSelected) TumaBlue else TumaGrayMid,
                    RoundedCornerShape(9.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            if (isSelected) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(RoundedCornerShape(5.dp))
                        .background(TumaBlue)
                )
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
            color = if (isSelected) TumaBlue else TumaBlack
        )
    }
}

@Composable
private fun SummaryRow(label: String, value: String, valueColor: Color = TumaBlack) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = TumaGray
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium,
            color = valueColor
        )
    }
}
