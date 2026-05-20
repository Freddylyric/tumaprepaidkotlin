package com.tuma.tumaprepaid.presentation.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuma.tumaprepaid.ui.theme.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ValidatingCardScreen(onComplete: () -> Unit) {
    var progress by remember { mutableStateOf(0) }
    var formatCheckDone by remember { mutableStateOf(false) }
    var binVerificationDone by remember { mutableStateOf(false) }
    var securityDone by remember { mutableStateOf(false) }

    val animatedProgress by animateFloatAsState(
        targetValue = progress / 100f,
        animationSpec = tween(durationMillis = 500),
        label = "progress"
    )

    LaunchedEffect(Unit) {
        delay(600)
        progress = 40
        formatCheckDone = true
        delay(700)
        progress = 70
        binVerificationDone = true
        delay(700)
        progress = 100
        securityDone = true
        delay(800)
        onComplete()
    }

    Scaffold(
        containerColor = TumaWhite,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Add Card",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = TumaBlack
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {}) {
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
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Card preview
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .height(190.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(Color(0xFFF0F0F0), Color(0xFFE0E0E0))
                        )
                    )
                    .padding(22.dp)
            ) {
                // Mastercard circles (orange/red)
                Row(modifier = Modifier.align(Alignment.TopEnd)) {
                    Box(
                        modifier = Modifier.size(28.dp).clip(CircleShape).background(TumaOrange)
                    )
                    Box(
                        modifier = Modifier.size(28.dp).offset(x = (-10).dp).clip(CircleShape)
                            .background(TumaRed.copy(alpha = 0.85f))
                    )
                }

                // Card number
                Text(
                    text = "4532  ········  8912",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = TumaBlack,
                    fontSize = 17.sp,
                    letterSpacing = 2.sp,
                    modifier = Modifier.align(Alignment.Center)
                )

                // Bottom info
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("CARD HOLDER", color = TumaGray, fontSize = 8.sp, letterSpacing = 1.sp)
                        Text("ADIRAN K. TUMA", color = TumaBlack, fontWeight = FontWeight.Medium, fontSize = 11.sp)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("EXPIRES", color = TumaGray, fontSize = 8.sp, letterSpacing = 1.sp)
                        Text("09/27", color = TumaBlack, fontWeight = FontWeight.Medium, fontSize = 11.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(36.dp))

            Text(
                text = "Validating Card",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                color = TumaBlack
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Checking card credentials and\nsecurity protocols.",
                style = MaterialTheme.typography.bodyMedium,
                color = TumaGray,
                textAlign = TextAlign.Center,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Animated progress dots
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(5) { index ->
                    val threshold = (index + 1) * 20
                    val isActive = progress >= threshold
                    Box(
                        modifier = Modifier
                            .size(if (isActive) 10.dp else 8.dp)
                            .clip(CircleShape)
                            .background(
                                if (isActive) TumaBlue else TumaDivider
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Check items
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ValidationCheckItem(
                    label = "FORMAT CHECK",
                    status = when {
                        formatCheckDone -> "100%"
                        else -> "..."
                    },
                    isComplete = formatCheckDone
                )
                ValidationCheckItem(
                    label = "BIN VERIFICATION",
                    status = when {
                        binVerificationDone -> "ACTIVE"
                        else -> "..."
                    },
                    isComplete = binVerificationDone
                )
                ValidationCheckItem(
                    label = "SECURITY HARDWARE",
                    status = when {
                        securityDone -> "VERIFIED"
                        !binVerificationDone -> "PENDING"
                        else -> "..."
                    },
                    isComplete = securityDone
                )
            }
        }
    }
}

@Composable
private fun ValidationCheckItem(label: String, status: String, isComplete: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(if (isComplete) TumaBlueLight else TumaLightGray)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(if (isComplete) TumaBlue else TumaGrayMid)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = if (isComplete) TumaBlue else TumaGray,
                letterSpacing = 0.5.sp
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = status,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = if (isComplete) TumaGreen else TumaGray
            )
            if (isComplete) {
                Spacer(modifier = Modifier.width(4.dp))
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .clip(CircleShape)
                        .background(TumaGreen),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Check,
                        contentDescription = null,
                        tint = TumaWhite,
                        modifier = Modifier.size(10.dp)
                    )
                }
            }
        }
    }
}
