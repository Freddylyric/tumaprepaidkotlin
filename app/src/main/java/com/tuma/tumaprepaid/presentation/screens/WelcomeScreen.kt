package com.tuma.tumaprepaid.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.SaveAlt
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuma.tumaprepaid.presentation.components.*
import com.tuma.tumaprepaid.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WelcomeScreen(onGetStartedClick: () -> Unit) {
    Scaffold(
        containerColor = TumaWhite,
        topBar = {
            TopAppBar(
                modifier = Modifier.padding(horizontal = 8.dp),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = TumaWhite
                ),
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(46.dp)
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
                                text = "Nice to see you again!",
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
                            imageVector = Icons.Default.SaveAlt,
                            contentDescription = "Downloads",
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
                            imageVector = Icons.Default.NotificationsNone,
                            contentDescription = "Notifications",
                            tint = TumaBlack,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(36.dp))

            // --- HERO HEADLINE ---
            Text(
                text = buildAnnotatedString {
                    append("Foreign exchange\nmade ")
                    withStyle(SpanStyle(color = TumaBlue, fontWeight = FontWeight.Bold)) {
                        append("effortless.")
                    }
                },
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
                lineHeight = 46.sp,
                color = TumaBlack,
                letterSpacing = (-1.5).sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // --- HERO SUBTITLE ---
            Text(
                text = "Buy forex and load your prepaid wallet without visiting a forex bureau or bank branch.",
                style = MaterialTheme.typography.bodyLarge,
                color = TumaGray,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                lineHeight = 24.sp,
                fontWeight = FontWeight.Medium,
                fontSize = 17.sp
            )

            Spacer(modifier = Modifier.height(48.dp))

            // --- SECTION HEADER ---
            Text(
                text = "WHAT'S YOUR GOAL?",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = TumaGrayMid,
                letterSpacing = 1.5.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp),
                textAlign = TextAlign.Start,
                fontSize = 13.sp
            )

            // --- GOAL FEATURE SELECTIONS ---
            WelcomeFeatureItem(
                icon = Icons.Default.Flight,
                title = "I'm travelling",
                subtitle = "Instant access to local currencies."
            )
            Spacer(modifier = Modifier.height(16.dp))
            WelcomeFeatureItem(
                icon = Icons.Default.Group,
                title = "I'm supporting family abroad",
                subtitle = "Send funds securely and quickly."
            )
            Spacer(modifier = Modifier.height(16.dp))
            WelcomeFeatureItem(
                icon = Icons.Default.CreditCard,
                title = "I already have a prepaid card",
                subtitle = "Top up your existing balance instantly."
            )

            Spacer(modifier = Modifier.height(56.dp))

            // --- MAIN CTA BUTTON ---
            TumaButton(
                text = "Get started",
                onClick = onGetStartedClick
            )

            Spacer(modifier = Modifier.height(16.dp))

            // --- SECONDARY ACTION LINK ---
            TextButton(onClick = {}) {
                Text(
                    text = "How it works",
                    color = TumaBlue,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // --- SECURITY TRUST FOOTER ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                SecurityBadge(text = "SECURE ENCRYPTION")
                Spacer(modifier = Modifier.width(20.dp))
                SecurityBadge(text = "BANK-LEVEL TRUST")
            }
        }
    }
}

@Composable
private fun SecurityBadge(text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = Icons.Default.VerifiedUser,
            contentDescription = null,
            tint = TumaGrayMid,
            modifier = Modifier.size(12.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = text,
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            color = TumaGrayMid,
            letterSpacing = 0.5.sp
        )
    }
}

@Composable
private fun WelcomeFeatureItem(
    icon: ImageVector,
    title: String,
    subtitle: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = TumaSurface.copy(alpha = 0.4f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp, horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(CircleShape)
                    .background(TumaBlueLight.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = TumaBlue,
                    modifier = Modifier.size(26.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = TumaBlack,
                    fontSize = 17.sp
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TumaGray,
                    lineHeight = 20.sp,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = TumaGrayMid.copy(alpha = 0.4f),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
