package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.HourglassBottom
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.WbTwilight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.MainViewModel
import com.example.ui.components.GlassBadge
import com.example.ui.components.GlassButton
import com.example.ui.components.GlassCard
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.IslamicGold
import com.example.ui.theme.StatusCompleted
import com.example.ui.theme.StatusMissed
import com.example.ui.theme.StatusPending
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSoftGreen
import com.example.ui.theme.TextWhite
import com.example.util.BrandLogoBadge
import com.example.util.BrandScaffoldBackground

@Composable
fun PrayerTimesScreen(
    viewModel: MainViewModel,
    onNavigateToPrayerConfirmation: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val userSettings by viewModel.userSettings.collectAsState()
    val todayRecords by viewModel.todayRecords.collectAsState()
    val currentPrayerName by viewModel.currentPrayerName.collectAsState()
    val nextPrayerName by viewModel.nextPrayerName.collectAsState()
    val nextPrayerTime by viewModel.nextPrayerTime.collectAsState()
    val countdownDisplay by viewModel.countdownDisplay.collectAsState()
    val countdownDigital by viewModel.countdownDigital.collectAsState()
    val liveClockBengali by viewModel.liveClockBengali.collectAsState()
    val liveClockTime by viewModel.liveClockTime.collectAsState()
    val todayDisplayDate by viewModel.todayDisplayDateFlow.collectAsState()

    val sunriseTime by viewModel.sunriseTime.collectAsState()
    val sunsetTime by viewModel.sunsetTime.collectAsState()
    val sehriTime by viewModel.sehriTime.collectAsState()
    val iftarTime by viewModel.iftarTime.collectAsState()

    val timings = remember(userSettings) {
        viewModel.repository.getPrayerTimingsForToday()
    }

    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )

    BrandScaffoldBackground(
        modifier = modifier.fillMaxSize(),
        useBlurredAsset = true
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
                // Title & Location with Brand Emblem
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        BrandLogoBadge(size = 40.dp)
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "নামাজের সময়সূচি",
                                color = TextWhite,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = todayDisplayDate,
                                color = TextSoftGreen,
                                fontSize = 12.sp
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0x3310B981))
                            .border(1.dp, Color(0x4034D399), RoundedCornerShape(12.dp))
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = EmeraldBright,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = userSettings.location,
                                color = TextWhite,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }

            // Real-time Live Clock & Calculation Method Card
            item {
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color(0x990A1D11),
                    borderColor = Color(0x4034D399)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "হিসাব পদ্ধতি",
                                color = TextMuted,
                                fontSize = 11.sp
                            )
                            Text(
                                text = userSettings.calculationMethod,
                                color = TextWhite,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        // Live Ticking Clock Display
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(EmeraldBright)
                                    .alpha(pulseAlpha)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = liveClockBengali,
                                color = EmeraldGlow,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Real-Time Solar & Fasting Card (Sehri, Sunrise, Sunset, Iftar)
            item {
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color(0xE606180D),
                    borderColor = Color(0x4010B981)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Sehri End
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.DarkMode, contentDescription = null, tint = IslamicGold, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("সেহরি শেষ", color = TextMuted, fontSize = 11.sp)
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(sehriTime, color = TextWhite, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }

                        // Sunrise
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.LightMode, contentDescription = null, tint = IslamicGold, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("সূর্যোদয়", color = TextMuted, fontSize = 11.sp)
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(sunriseTime, color = TextWhite, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }

                        // Sunset / Iftar
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.WbTwilight, contentDescription = null, tint = EmeraldBright, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("সূর্যাস্ত / ইফতার", color = TextMuted, fontSize = 11.sp)
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(sunsetTime, color = EmeraldGlow, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Real-Time Next Prayer Countdown Hero Card
            item {
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color(0xE6081B0E),
                    borderColor = EmeraldBright,
                    borderWidth = 1.5.dp
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(EmeraldBright)
                                    .alpha(pulseAlpha)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "চলমান ওয়াক্ত: $currentPrayerName • পরবর্তী: $nextPrayerName ($nextPrayerTime)",
                                color = TextSoftGreen,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = countdownDigital,
                            color = TextWhite,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "পরবর্তী নামাজ পর্যন্ত বাকি: $countdownDisplay",
                            color = EmeraldGlow,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // List of 5 Prayers with Real-Time ongoing highlight
            items(timings) { timing ->
                val record = todayRecords.find { it.prayer == timing.name }
                val status = record?.status ?: "PENDING"
                val isOngoing = timing.name == currentPrayerName
                val isNext = timing.name == nextPrayerName

                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("timing_card_${timing.name}"),
                    backgroundColor = when {
                        isOngoing -> Color(0xF0082E18)
                        isNext -> Color(0xDD092414)
                        status == "COMPLETED" -> Color(0xCC05180C)
                        else -> Color(0xCC09130B)
                    },
                    borderColor = when {
                        isOngoing -> EmeraldGlow
                        isNext -> EmeraldBright
                        status == "COMPLETED" -> EmeraldBright.copy(alpha = 0.6f)
                        else -> Color(0x3334D399)
                    },
                    borderWidth = if (isOngoing) 1.8.dp else if (isNext) 1.4.dp else 1.dp,
                    onClick = { onNavigateToPrayerConfirmation(timing.name) }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = timing.name,
                                    color = TextWhite,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                if (isOngoing) {
                                    Spacer(modifier = Modifier.width(8.dp))
                                    GlassBadge(
                                        text = "● চলমান ওয়াক্ত",
                                        color = EmeraldGlow,
                                        backgroundColor = Color(0x4010B981)
                                    )
                                } else if (isNext) {
                                    Spacer(modifier = Modifier.width(8.dp))
                                    GlassBadge(
                                        text = "পরবর্তী",
                                        color = EmeraldBright,
                                        backgroundColor = Color(0x3310B981)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Row {
                                Text(
                                    text = "শুরু: ${timing.formattedStart}",
                                    color = if (isOngoing) TextSoftGreen else TextMuted,
                                    fontSize = 13.sp,
                                    fontWeight = if (isOngoing) FontWeight.SemiBold else FontWeight.Normal
                                )
                                Spacer(modifier = Modifier.width(16.dp))
                                Text(
                                    text = "শেষ: ${timing.formattedEnd}",
                                    color = TextMuted,
                                    fontSize = 13.sp
                                )
                            }
                        }

                        // Right: Status Badge & Tap Icon
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            when (status) {
                                "COMPLETED" -> {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = "Completed",
                                        tint = StatusCompleted,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                "MISSED" -> {
                                    GlassBadge(
                                        text = "মিস",
                                        color = StatusMissed,
                                        backgroundColor = Color(0x33EF4444)
                                    )
                                }
                                else -> {
                                    if (isOngoing) {
                                        GlassButton(
                                            text = "তাগিদ ও আদায়",
                                            onClick = { viewModel.openWaqtReminderWindow(timing.name) },
                                            isPrimary = true,
                                            testTag = "record_btn_${timing.name}"
                                        )
                                    } else {
                                        GlassButton(
                                            text = "রেকর্ড",
                                            onClick = { viewModel.openWaqtReminderWindow(timing.name) },
                                            isPrimary = false,
                                            testTag = "record_btn_${timing.name}"
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}
