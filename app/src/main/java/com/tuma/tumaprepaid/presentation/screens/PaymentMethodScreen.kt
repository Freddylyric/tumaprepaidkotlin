package com.tuma.tumaprepaid.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuma.tumaprepaid.presentation.components.TumaButton
import com.tuma.tumaprepaid.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentMethodScreen(onBackClick: () -> Unit, onMethodSelected: (String) -> Unit) {
    var selectedMethod by remember { mutableStateOf("M-Pesa") }

    Scaffold(
        containerColor = TumaWhite,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Select Payment Method",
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
                colors = TopAppBarDefaults.topAppBarColors(containerColor = TumaWhite)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Amount display
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "TOTAL AMOUNT",
                    style = MaterialTheme.typography.labelMedium,
                    color = TumaGray,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "$ 1,110.25",
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = 40.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = TumaBlue
                    )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "KES 14,294",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TumaGray
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Method options
            PaymentMethodOption(
                title = "MPESA Top Up",
                subtitle = "Fast and reliable mobile money transfer",
                icon = Icons.Default.PhoneAndroid,
                iconBg = MpesaGreenLight,
                iconTint = MpesaGreen,
                isSelected = selectedMethod == "M-Pesa",
                onClick = { selectedMethod = "M-Pesa" }
            )

            Spacer(modifier = Modifier.height(14.dp))

            PaymentMethodOption(
                title = "Card Top Up",
                subtitle = "Support for All Cards. Charges may apply.",
                icon = Icons.Default.CreditCard,
                iconBg = TumaBlueLight,
                iconTint = TumaBlue,
                isSelected = selectedMethod == "Card",
                onClick = { selectedMethod = "Card" }
            )

            Spacer(modifier = Modifier.weight(1f))

            // Notice
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(TumaSurface)
                    .padding(12.dp),
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    Icons.Default.Lock,
                    contentDescription = null,
                    tint = TumaGray,
                    modifier = Modifier.size(14.dp).padding(top = 1.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "By proceeding, you agree to our Terms of Service and Privacy Policy. Payments are secured end-to-end.",
                    style = MaterialTheme.typography.labelSmall,
                    color = TumaGray,
                    lineHeight = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            TumaButton(
                text = "Continue to Payment",
                onClick = { onMethodSelected(selectedMethod) }
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun PaymentMethodOption(
    title: String,
    subtitle: String,
    icon: ImageVector,
    iconBg: Color,
    iconTint: Color,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) TumaBlue else TumaDivider,
                shape = RoundedCornerShape(16.dp)
            )
            .background(if (isSelected) TumaBlueLight.copy(alpha = 0.3f) else TumaWhite)
            .clickable { onClick() }
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(26.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = TumaBlack
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = TumaGray,
                    lineHeight = 16.sp
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(CircleShape)
                    .border(
                        2.dp,
                        if (isSelected) TumaBlue else TumaDivider,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isSelected) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(CircleShape)
                            .background(TumaBlue)
                    )
                }
            }
        }
    }
}
