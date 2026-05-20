package com.tuma.tumaprepaid.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuma.tumaprepaid.presentation.components.TumaButton
import com.tuma.tumaprepaid.presentation.components.TumaTextField
import com.tuma.tumaprepaid.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCardScreen(onBackClick: () -> Unit, onContinueClick: () -> Unit) {
    var cardHolderName by remember { mutableStateOf("") }
    var cardNumber by remember { mutableStateOf("") }
    var expiryDate by remember { mutableStateOf("") }
    var cvv by remember { mutableStateOf("") }
    var saveCard by remember { mutableStateOf(true) }

    val isVisa = cardNumber.startsWith("4")
    val displayNumber = when {
        cardNumber.isEmpty() -> "**** **** **** ****"
        cardNumber.length <= 4 -> cardNumber.padEnd(4, '*').chunked(4).joinToString(" ")
        else -> {
            val cleaned = cardNumber.filter { it.isDigit() }.take(16)
            val padded = cleaned.padEnd(16, '*')
            padded.chunked(4).joinToString(" ")
        }
    }

    Scaffold(
        containerColor = TumaWhite,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Add New Card",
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
                        Icon(
                            Icons.Default.HelpOutline,
                            contentDescription = "Help",
                            tint = TumaGray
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

            // Card preview
            CardPreview(
                displayNumber = displayNumber,
                cardHolder = cardHolderName.ifEmpty { "CARDHOLDER NAME" },
                expiry = expiryDate.ifEmpty { "MM/YY" },
                isVisa = isVisa
            )

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Card Details",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = TumaBlack
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Securely link your card for instant account funding.",
                style = MaterialTheme.typography.bodySmall,
                color = TumaGray
            )

            Spacer(modifier = Modifier.height(20.dp))

            TumaTextField(
                value = cardHolderName,
                onValueChange = { cardHolderName = it },
                label = "CARDHOLDER NAME",
                placeholder = "Johnathan Doe"
            )

            Spacer(modifier = Modifier.height(16.dp))

            TumaTextField(
                value = cardNumber,
                onValueChange = {
                    if (it.filter { c -> c.isDigit() }.length <= 16) {
                        cardNumber = it
                    }
                },
                label = "CARD NUMBER",
                placeholder = "0000 0000 0000 0000",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                trailingIcon = {
                    Icon(
                        Icons.Default.Lock,
                        contentDescription = null,
                        tint = TumaGrayMid,
                        modifier = Modifier.size(18.dp)
                    )
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TumaTextField(
                    value = expiryDate,
                    onValueChange = { if (it.length <= 5) expiryDate = it },
                    label = "EXPIRY DATE",
                    placeholder = "MM/YY",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                TumaTextField(
                    value = cvv,
                    onValueChange = { if (it.length <= 3) cvv = it },
                    label = "CVV",
                    placeholder = "•••",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Save card toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Save card for future payments",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = TumaBlack
                    )
                    Text(
                        text = "Encrypted & stored by Tuma Vault",
                        style = MaterialTheme.typography.bodySmall,
                        color = TumaGray
                    )
                }
                Switch(
                    checked = saveCard,
                    onCheckedChange = { saveCard = it },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = TumaWhite,
                        checkedTrackColor = TumaBlue,
                        uncheckedThumbColor = TumaWhite,
                        uncheckedTrackColor = TumaDivider
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Security badge
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(TumaLightGray)
                    .padding(12.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.Lock,
                    contentDescription = null,
                    tint = TumaGray,
                    modifier = Modifier.size(12.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "PCI DSS LEVEL 1 COMPLIANT SECURITY",
                    style = MaterialTheme.typography.labelSmall,
                    color = TumaGray,
                    letterSpacing = 0.5.sp
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            TumaButton(
                text = "Add & Continue  →",
                onClick = onContinueClick,
                enabled = cardHolderName.isNotEmpty() && cardNumber.length >= 16
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun CardPreview(
    displayNumber: String,
    cardHolder: String,
    expiry: String,
    isVisa: Boolean
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(
                Brush.linearGradient(
                    colors = if (isVisa)
                        listOf(CardBlueGradientStart, CardBlueGradientEnd)
                    else
                        listOf(CardDark, Color(0xFF2C2C3E))
                )
            )
            .padding(24.dp)
    ) {
        // Card network logo
        if (isVisa) {
            Text(
                text = "VISA",
                color = TumaWhite,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 20.sp,
                letterSpacing = 2.sp,
                modifier = Modifier.align(Alignment.TopEnd)
            )
        } else {
            Row(modifier = Modifier.align(Alignment.TopEnd)) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(TumaOrange)
                )
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .offset(x = (-10).dp)
                        .clip(CircleShape)
                        .background(TumaRed.copy(alpha = 0.85f))
                )
            }
        }

        // Chip
        Box(
            modifier = Modifier
                .size(width = 36.dp, height = 28.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(Color(0xFFD4A843))
        )

        // Card number
        Text(
            text = displayNumber,
            color = TumaWhite,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            letterSpacing = 2.sp,
            modifier = Modifier.align(Alignment.Center)
        )

        // Bottom info
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Column {
                Text(
                    text = "CARD HOLDER",
                    color = TumaWhite.copy(alpha = 0.6f),
                    fontSize = 9.sp,
                    letterSpacing = 1.sp
                )
                Text(
                    text = cardHolder.uppercase().take(20),
                    color = TumaWhite,
                    fontWeight = FontWeight.Medium,
                    fontSize = 13.sp
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "EXPIRES",
                    color = TumaWhite.copy(alpha = 0.6f),
                    fontSize = 9.sp,
                    letterSpacing = 1.sp
                )
                Text(
                    text = expiry,
                    color = TumaWhite,
                    fontWeight = FontWeight.Medium,
                    fontSize = 13.sp
                )
            }
        }
    }
}
