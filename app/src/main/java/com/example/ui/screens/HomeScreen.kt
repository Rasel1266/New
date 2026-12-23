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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.MainViewModel
import com.example.ui.components.GlassBadge
import com.example.ui.components.GlassButton
import com.example.ui.components.GlassCard
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.IslamicGold
import com.example.ui.theme.IslamicGoldSoft
import com.example.ui.theme.StatusCompleted
import com.example.ui.theme.StatusMissed
import com.example.ui.theme.StatusPending
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSoftGreen
import com.example.ui.theme.TextWhite
import com.example.util.BrandLogoBadge
import com.example.util.BrandScaffoldBackground
import com.example.util.QiblaCalculator

@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    onNavigateToPrayerConfirmation: (String) -> Unit,
    onNavigateToQibla: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val userSettings by viewModel.userSettings.collectAsState()
    val todayRecords by viewModel.todayRecords.collectAsState()
    val currentPrayerName by viewModel.currentPrayerName.collectAsState()
    val nextPrayerName by viewModel.nextPrayerName.collectAsState()
    val nextPrayerTime by viewModel.nextPrayerTime.collectAsState()
    val countdownDisplay by viewModel.countdownDisplay.collectAsState()
    val countdownDigital by viewModel.countdownDigital.collectAsState()
    val currentPrayerProgress by viewModel.currentPrayerProgress.collectAsState()
    val liveClockBengali by viewModel.liveClockBengali.collectAsState()
    val liveClockTime by viewModel.liveClockTime.collectAsState()
    val todayDisplayDate by viewModel.todayDisplayDateFlow.collectAsState()
    val confirmationSuccessMsg by viewModel.confirmationSuccessMsg.collectAsState()

    val todayTimings = remember(userSettings) {
        viewModel.repository.getPrayerTimingsForToday()
    }

    // Blinking live pulse animation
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(6.dp))
                // Professional Header with Centralized Brand Emblem & Greeting
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // User Avatar or Logo with Profile click affordance
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(CircleShape)
                                .background(Color(0x33064E3B))
                                .border(1.8.dp, EmeraldBright, CircleShape)
                                .clickable { onNavigateToProfile() },
                            contentAlignment = Alignment.Center
                        ) {
                            if (!userSettings.profilePictureUri.isNullOrBlank()) {
                                AsyncImage(
                                    model = userSettings.profilePictureUri,
                                    contentDescription = "Profile",
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(CircleShape),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                IslamicPresetAvatarBadge(
                                    preset = userSettings.avatarPreset,
                                    size = 46.dp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(
                            modifier = Modifier.clickable { onNavigateToProfile() }
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "আসসালামু আলাইকুম",
                                    color = TextSoftGreen,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "✎",
                                    color = EmeraldGlow,
                                    fontSize = 12.sp
                                )
                            }
                            Text(
                                text = userSettings.userName,
                                color = TextWhite,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    // Location & Weather Pill (Clickable to change district profile)
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0x33064E3B))
                            .border(1.dp, Color(0x4034D399), RoundedCornerShape(16.dp))
                            .clickable { viewModel.openProfileDialog() }
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Column(horizontalAlignment = Alignment.End) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.LocationOn,
                                    contentDescription = null,
                                    tint = EmeraldBright,
                                    modifier = Modifier.size(13.dp)
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = userSettings.location,
                                    color = TextWhite,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.WbSunny,
                                    contentDescription = null,
                                    tint = IslamicGold,
                                    modifier = Modifier.size(12.dp)
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = "২৯°C • রোদোজ্জ্বল",
                                    color = TextSoftGreen,
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Real-time Date and Live Ticking Clock Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = todayDisplayDate,
                        color = Color(0xAA94A3B8),
                        fontSize = 12.sp,
                        modifier = Modifier.weight(1f)
                    )

                    // Live Ticking Clock Pill with glowing pulsing green dot
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0x33052E16))
                            .border(1.dp, Color(0x6610B981), RoundedCornerShape(12.dp))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(EmeraldBright)
                                    .alpha(pulseAlpha)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = liveClockBengali,
                                color = EmeraldGlow,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Success feedback toast card
            if (confirmationSuccessMsg != null) {
                item {
                    GlassCard(
                        modifier = Modifier.fillMaxWidth(),
                        backgroundColor = Color(0xEE064E3B),
                        borderColor = EmeraldBright
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = EmeraldGlow,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = confirmationSuccessMsg ?: "",
                                    color = TextWhite,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Dismiss",
                                tint = TextSoftGreen,
                                modifier = Modifier
                                    .clickable { viewModel.clearConfirmationMsg() }
                                    .padding(4.dp)
                            )
                        }
                    }
                }
            }

            // HERO REAL-TIME NEXT PRAYER & LIVE COUNTDOWN WIDGET
            item {
                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("next_prayer_card"),
                    backgroundColor = Color(0xF2061A0D),
                    borderColor = EmeraldBright,
                    borderWidth = 1.5.dp
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                // Ongoing Waqt indicator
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
                                        text = "চলমান ওয়াক্ত: $currentPrayerName",
                                        color = TextSoftGreen,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                                Spacer(modifier = Modifier.height(2.dp))
                                Row(verticalAlignment = Alignment.Bottom) {
                                    Text(
                                        text = nextPrayerName,
                                        color = TextWhite,
                                        fontSize = 28.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "পরবর্তী",
                                        color = EmeraldGlow,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Medium,
                                        modifier = Modifier.padding(bottom = 4.dp)
                                    )
                                }
                            }

                            // Glowing Digital Countdown Badge (ticking every second)
                            Box(
                                modifier = Modifier
                                    .shadow(10.dp, RoundedCornerShape(16.dp), spotColor = EmeraldBright)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(
                                        Brush.linearGradient(
                                            colors = listOf(Color(0x80065F46), Color(0x9910B981))
                                        )
                                    )
                                    .border(1.2.dp, EmeraldGlow, RoundedCornerShape(16.dp))
                                    .padding(horizontal = 14.dp, vertical = 8.dp)
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = "বাকি আছে (লাইভ)",
                                        color = TextSoftGreen,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = countdownDigital,
                                        color = TextWhite,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold,
                                        letterSpacing = 1.sp
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Real-Time Progress Bar for current waqt
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = countdownDisplay,
                                    color = TextSoftGreen,
                                    fontSize = 12.sp
                                )
                                Text(
                                    text = "${(currentPrayerProgress * 100).toInt()}% সমাপ্ত",
                                    color = Color(0xAA94A3B8),
                                    fontSize = 11.sp
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            LinearProgressIndicator(
                                progress = { currentPrayerProgress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp)),
                                color = EmeraldBright,
                                trackColor = Color(0x3310B981),
                                strokeCap = StrokeCap.Round
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.AccessTime,
                                    contentDescription = null,
                                    tint = TextMuted,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "শুরু: $nextPrayerTime",
                                    color = TextMuted,
                                    fontSize = 13.sp
                                )
                            }

                            GlassButton(
                                text = "ওয়াক্ত তাগিদ ও আদায়",
                                onClick = { viewModel.openWaqtReminderWindow(currentPrayerName) },
                                isPrimary = true,
                                testTag = "record_next_prayer_button"
                            )
                        }
                    }
                }
            }

            // 30-MINUTE PRAYER REMINDER SYSTEM STATUS CARD (CORE FEATURE - INTERACTIVE)
            item {
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color(0xD906160B),
                    borderColor = Color(0x66F59E0B),
                    onClick = { viewModel.openWaqtReminderWindow(currentPrayerName) }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .background(Color(0x33F59E0B)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.NotificationsActive,
                                    contentDescription = null,
                                    tint = IslamicGold,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "ওয়াক্তের তাগিদ রিমাইন্ডার",
                                        color = TextWhite,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    if (userSettings.strictMode) {
                                        Text(
                                            text = "Strict",
                                            color = IslamicGold,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                                Text(
                                    text = "ওয়াক্ত শুরুর ${userSettings.reminderDelayMinutes}মি পর ফুল-স্ক্রিন উইন্ডো সক্রিয়",
                                    color = TextMuted,
                                    fontSize = 11.sp
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0x33F59E0B))
                                .border(1.dp, Color(0x80F59E0B), RoundedCornerShape(12.dp))
                                .clickable { viewModel.openWaqtReminderWindow(currentPrayerName) }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = "উইন্ডো খুলুন ›",
                                color = IslamicGold,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // QIBLA COMPASS QUICK ACTION CARD
            item {
                val qiblaDeg = remember(userSettings.userDistrict) {
                    val coords = QiblaCalculator.getCoordinatesForDistrict(userSettings.userDistrict)
                    QiblaCalculator.calculateQiblaBearing(coords.first, coords.second)
                }

                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("qibla_quick_card"),
                    backgroundColor = Color(0xD9051B0E),
                    borderColor = Color(0x6610B981),
                    onClick = onNavigateToQibla
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(Color(0x3310B981))
                                    .border(1.dp, Color(0x6634D399), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Explore,
                                    contentDescription = "Qibla Compass",
                                    tint = EmeraldBright,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "কিবলা কম্পাস",
                                        color = TextWhite,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    GlassBadge(
                                        text = "${QiblaCalculator.toBengaliDigits(qiblaDeg.toInt())}°",
                                        color = IslamicGold,
                                        backgroundColor = Color(0x33F59E0B)
                                    )
                                }
                                Text(
                                    text = "${userSettings.userDistrict} থেকে পবিত্র কাবার দিক নির্ণয় করুন",
                                    color = TextSoftGreen,
                                    fontSize = 11.sp
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0x3310B981))
                                .border(1.dp, Color(0x8010B981), RoundedCornerShape(12.dp))
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = "দিক খুঁজুন ›",
                                color = EmeraldGlow,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // SECTION HEADER: আজকের নামাজ
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "আজকের নামাজ",
                        color = TextWhite,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "৫ ওয়াক্ত জামাত ও রেকর্ড",
                        color = TextSoftGreen,
                        fontSize = 12.sp
                    )
                }
            }

            // 5 PRAYER CARDS WITH REAL-TIME TIMINGS AND ACTIVE HIGHLIGHT
            items(todayTimings) { timing ->
                val pName = timing.name
                val record = todayRecords.find { it.prayer == pName }

                val status = record?.status ?: "PENDING"
                val location = record?.location ?: "মসজিদ"
                val isJamaat = record?.jamaat ?: false
                val completedTime = record?.completedAt
                val isOngoing = (pName == currentPrayerName)
                val isUpcoming = (pName == nextPrayerName)

                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("prayer_card_${pName}"),
                    backgroundColor = when {
                        status == "COMPLETED" -> Color(0xE6051B0D)
                        status == "MISSED" -> Color(0xE61A0A0A)
                        isOngoing -> Color(0xF0082E18)
                        isUpcoming -> Color(0xE6082414)
                        else -> Color(0xDD09150C)
                    },
                    borderColor = when {
                        status == "COMPLETED" -> EmeraldBright.copy(alpha = 0.8f)
                        status == "MISSED" -> StatusMissed.copy(alpha = 0.8f)
                        isOngoing -> EmeraldGlow
                        isUpcoming -> EmeraldBright.copy(alpha = 0.7f)
                        else -> Color(0x3334D399)
                    },
                    borderWidth = if (isOngoing) 1.8.dp else if (status == "COMPLETED" || isUpcoming) 1.2.dp else 1.dp,
                    onClick = { onNavigateToPrayerConfirmation(pName) }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Left: Arabic script + Bengali Name + Time
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            // Icon Box
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(
                                        when {
                                            status == "COMPLETED" -> Color(0x3310B981)
                                            status == "MISSED" -> Color(0x33EF4444)
                                            isOngoing -> Color(0x4D10B981)
                                            else -> Color(0x1AFFFFFF)
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = timing.arabicName,
                                    color = when {
                                        status == "COMPLETED" || isOngoing -> EmeraldBright
                                        status == "MISSED" -> StatusMissed
                                        else -> TextSoftGreen
                                    },
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = pName,
                                        color = TextWhite,
                                        fontSize = 17.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    if (status == "COMPLETED") {
                                        GlassBadge(
                                            text = "✓ আদায়",
                                            color = StatusCompleted,
                                            backgroundColor = Color(0x3322C55E)
                                        )
                                    } else if (status == "MISSED") {
                                        GlassBadge(
                                            text = "✕ মিস",
                                            color = StatusMissed,
                                            backgroundColor = Color(0x33EF4444)
                                        )
                                    } else if (isOngoing) {
                                        GlassBadge(
                                            text = "● চলমান ওয়াক্ত",
                                            color = EmeraldGlow,
                                            backgroundColor = Color(0x4010B981)
                                        )
                                    } else {
                                        GlassBadge(
                                            text = "অপেক্ষমান",
                                            color = StatusPending,
                                            backgroundColor = Color(0x33F59E0B)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = "ওয়াক্ত: ${timing.formattedStart} - ${timing.formattedEnd}",
                                    color = if (isOngoing) TextSoftGreen else TextMuted,
                                    fontSize = 12.sp,
                                    fontWeight = if (isOngoing) FontWeight.SemiBold else FontWeight.Normal
                                )
                            }
                        }

                        // Right: Location & Jamaat info or Tap affordance
                        Column(horizontalAlignment = Alignment.End) {
                            if (status == "COMPLETED") {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    if (isJamaat) {
                                        GlassBadge(
                                            text = "🕌 জামাত",
                                            color = EmeraldBright,
                                            backgroundColor = Color(0x2610B981)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                    }
                                    Text(
                                        text = location,
                                        color = TextSoftGreen,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                                if (completedTime != null) {
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "আদায়: $completedTime",
                                        color = Color(0xAA94A3B8),
                                        fontSize = 11.sp
                                    )
                                }
                            } else {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (isOngoing) Color(0x4010B981) else Color(0x2210B981))
                                        .border(
                                            1.dp,
                                            if (isOngoing) EmeraldGlow else Color(0x4034D399),
                                            RoundedCornerShape(10.dp)
                                        )
                                        .padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = if (isOngoing) "আদায় করুন ›" else "রেকর্ড করুন ›",
                                        color = EmeraldGlow,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Daily Quran Ayat & Hadith Wisdom Card
            item {
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color(0xEE05160B),
                    borderColor = Color(0x55F59E0B)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                tint = IslamicGold,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "আজকের আয়াত ও প্রজ্ঞাময় বাণী",
                                color = IslamicGoldSoft,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "إِنَّ الصَّلَاةَ كَانَتْ عَلَى الْمُؤْمِنِينَ كِتَابًا مَّوْقُوتًا",
                            color = TextWhite,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "“নিশ্চয় সালাত মুমিনদের উপর নির্দিষ্ট সময়ে ফরজ করা হয়েছে।”",
                            color = TextSoftGreen,
                            fontSize = 13.sp,
                            lineHeight = 18.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "— সূরা আন-নিসা: ১০৩",
                            color = TextMuted,
                            fontSize = 11.sp
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}
