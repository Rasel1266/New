package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.MainViewModel
import com.example.ui.components.GlassButton
import com.example.ui.components.GlassCard
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.IslamicGold
import com.example.ui.theme.StatusCompleted
import com.example.ui.theme.StatusMissed
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSoftGreen
import com.example.ui.theme.TextWhite
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

import com.example.util.BrandLogoBadge
import com.example.util.BrandScaffoldBackground

@Composable
fun PrayerConfirmationScreen(
    prayerName: String,
    viewModel: MainViewModel,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedLocation by remember { mutableStateOf("মসজিদ") }
    var isJamaat by remember { mutableStateOf(true) }
    var customTime by remember {
        mutableStateOf(SimpleDateFormat("hh:mm a", Locale.US).format(Date()))
    }
    var showMissedReasonDialog by remember { mutableStateOf(false) }
    var missedReason by remember { mutableStateOf("") }

    val scrollState = rememberScrollState()

    BrandScaffoldBackground(
        modifier = modifier.fillMaxSize(),
        useBlurredAsset = false
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Bar with Dismiss
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.NotificationsActive,
                        contentDescription = null,
                        tint = IslamicGold,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "নামাজ নিশ্চিতকরণ",
                        color = TextSoftGreen,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color(0x33FFFFFF))
                        .clickable(onClick = onClose),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = TextWhite,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Main Title
            Text(
                text = "${prayerName}ের নামাজ",
                color = TextWhite,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "আপনি কি নামাজ আদায় করেছেন?",
                color = EmeraldGlow,
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Question 1: কোথায় পড়েছেন?
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                backgroundColor = Color(0xCC08160B),
                borderColor = Color(0x6634D399)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "কোথায় পড়েছেন?",
                        color = TextWhite,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        val locations = listOf(
                            Pair("মসজিদ", "🕌 মসজিদে"),
                            Pair("বাসায়", "🏠 বাসায়"),
                            Pair("অন্য কোথাও", "📍 অন্য কোথাও")
                        )

                        locations.forEach { (key, label) ->
                            val isSel = selectedLocation == key
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(
                                        if (isSel) Color(0x4010B981) else Color(0x1AFFFFFF)
                                    )
                                    .border(
                                        1.2.dp,
                                        if (isSel) EmeraldBright else Color(0x26FFFFFF),
                                        RoundedCornerShape(14.dp)
                                    )
                                    .clickable {
                                        selectedLocation = key
                                        if (key == "মসজিদ") isJamaat = true
                                    }
                                    .padding(vertical = 12.dp, horizontal = 4.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = label,
                                    color = if (isSel) TextWhite else TextMuted,
                                    fontSize = 12.sp,
                                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Question 2: জামাতে পড়েছেন?
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                backgroundColor = Color(0xCC08160B),
                borderColor = Color(0x6634D399)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "জামাতে পড়েছেন?",
                        color = TextWhite,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Yes Button
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(if (isJamaat) Color(0x4010B981) else Color(0x1AFFFFFF))
                                .border(
                                    1.2.dp,
                                    if (isJamaat) EmeraldBright else Color(0x26FFFFFF),
                                    RoundedCornerShape(14.dp)
                                )
                                .clickable { isJamaat = true }
                                .padding(vertical = 14.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "✓ হ্যাঁ",
                                color = if (isJamaat) TextWhite else TextMuted,
                                fontSize = 15.sp,
                                fontWeight = if (isJamaat) FontWeight.Bold else FontWeight.Normal
                            )
                        }

                        // No Button
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(if (!isJamaat) Color(0x4010B981) else Color(0x1AFFFFFF))
                                .border(
                                    1.2.dp,
                                    if (!isJamaat) EmeraldBright else Color(0x26FFFFFF),
                                    RoundedCornerShape(14.dp)
                                )
                                .clickable { isJamaat = false }
                                .padding(vertical = 14.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "✕ না",
                                color = if (!isJamaat) TextWhite else TextMuted,
                                fontSize = 15.sp,
                                fontWeight = if (!isJamaat) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Question 3: কখন আদায় করেছেন?
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                backgroundColor = Color(0xCC08160B),
                borderColor = Color(0x6634D399)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "কখন আদায় করেছেন?",
                            color = TextWhite,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "বর্তমান সময় হিসেবে নির্ধারণ",
                            color = TextMuted,
                            fontSize = 12.sp
                        )
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0x3310B981))
                            .border(1.dp, EmeraldBright, RoundedCornerShape(12.dp))
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = customTime,
                            color = EmeraldGlow,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            // Primary Complete Button
            GlassButton(
                text = "নামাজ সম্পন্ন হয়েছে ✓",
                onClick = {
                    viewModel.recordCompleted(
                        prayerName = prayerName,
                        location = selectedLocation,
                        isJamaat = isJamaat,
                        completedTime = customTime
                    )
                    onClose()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .testTag("confirm_prayer_completed_button"),
                isPrimary = true,
                icon = Icons.Default.Check
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Missed Prayer Option (Clear, visible and not hidden)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0x33EF4444))
                    .border(1.dp, Color(0x66EF4444), RoundedCornerShape(16.dp))
                    .clickable { showMissedReasonDialog = !showMissedReasonDialog }
                    .padding(vertical = 14.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "মিস হয়েছে (নামাজ আদায় করা হয়নি)",
                    color = Color(0xFFFCA5A5),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            // Missed Reason expansion
            AnimatedVisibility(visible = showMissedReasonDialog) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp)
                ) {
                    OutlinedTextField(
                        value = missedReason,
                        onValueChange = { missedReason = it },
                        label = { Text("মিস হওয়ার কারণ (ঐচ্ছিক)", color = TextMuted) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = TextWhite,
                            unfocusedTextColor = TextWhite,
                            focusedBorderColor = StatusMissed,
                            unfocusedBorderColor = Color(0x44EF4444)
                        ),
                        shape = RoundedCornerShape(14.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    GlassButton(
                        text = "মিস নিশ্চিত করুন",
                        onClick = {
                            viewModel.recordMissed(
                                prayerName = prayerName,
                                reason = if (missedReason.isNotBlank()) missedReason else null
                            )
                            onClose()
                        },
                        modifier = Modifier.fillMaxWidth(),
                        isPrimary = false,
                        testTag = "confirm_missed_button"
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}
