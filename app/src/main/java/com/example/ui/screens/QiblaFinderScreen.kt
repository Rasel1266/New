package com.example.ui.screens

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CompassCalibration
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.MainViewModel
import com.example.ui.components.GlassBadge
import com.example.ui.components.GlassCard
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.IslamicGold
import com.example.ui.theme.IslamicGoldSoft
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSoftGreen
import com.example.ui.theme.TextWhite
import com.example.util.BrandLogoBadge
import com.example.util.BrandScaffoldBackground
import com.example.util.QiblaCalculator
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * Premium Qibla Finder Screen (কিবলা কম্পাস).
 * Features real-time hardware compass tracking, accurate spherical Qibla direction,
 * haptic alignment pulse, clear Bengali instructions, and Dark Glassmorphism aesthetics
 * using the subtle flower background image.
 */
@Composable
fun QiblaFinderScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val userSettings by viewModel.userSettings.collectAsState()
    val compassData by viewModel.compassSensorManager.compassData.collectAsState()

    // Register / Unregister sensor with lifecycle
    DisposableEffect(Unit) {
        viewModel.compassSensorManager.startListening()
        onDispose {
            viewModel.compassSensorManager.stopListening()
        }
    }

    BackHandler {
        onBack()
    }

    // Exact Qibla bearing and distance for user's selected district
    val coordinates = remember(userSettings.userDistrict) {
        QiblaCalculator.getCoordinatesForDistrict(userSettings.userDistrict)
    }
    val qiblaBearing = remember(coordinates) {
        QiblaCalculator.calculateQiblaBearing(coordinates.first, coordinates.second)
    }
    val distanceKm = remember(coordinates) {
        QiblaCalculator.calculateDistanceToKaabaKm(coordinates.first, coordinates.second)
    }

    // Manual simulation azimuth (for emulators or manual test)
    var isSimulationMode by remember { mutableStateOf(!compassData.hasHardwareSensor) }
    var simulatedAzimuth by remember { mutableFloatStateOf(compassData.azimuthDegrees) }

    val activeAzimuth = if (isSimulationMode) simulatedAzimuth else compassData.azimuthDegrees

    // Smooth animation for compass dial
    val animatedAzimuth by animateFloatAsState(
        targetValue = activeAzimuth,
        animationSpec = tween(durationMillis = 150, easing = LinearEasing),
        label = "compassAzimuth"
    )

    // Calculate angle difference between device heading and Kaaba
    val diff = (qiblaBearing - activeAzimuth + 360.0) % 360.0
    val normalizedDiff = if (diff > 180.0) diff - 360.0 else diff
    val isAligned = abs(normalizedDiff) <= 3.5

    // Throttle haptic vibration on alignment
    var lastVibrateTime by remember { mutableLongStateOf(0L) }
    LaunchedEffect(isAligned) {
        if (isAligned && userSettings.vibration) {
            val now = System.currentTimeMillis()
            if (now - lastVibrateTime > 1500) {
                lastVibrateTime = now
                triggerHapticFeedback(context)
            }
        }
    }

    // Infinite pulsing glow animation when aligned
    val infiniteTransition = rememberInfiniteTransition(label = "alignedPulse")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 0.95f,
        animationSpec = infiniteRepeatable(
            animation = tween(900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowAlpha"
    )

    // Background: Dark Glassmorphism with subtle floral asset
    BrandScaffoldBackground(
        modifier = modifier.fillMaxSize(),
        useBlurredAsset = true,
        overlayAlpha = 0.85f
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // ==================== TOP APP BAR ====================
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xF005140A))
                    .border(1.dp, Color(0x4034D399), RoundedCornerShape(20.dp))
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color(0x3310B981))
                                .border(1.dp, Color(0x6634D399), CircleShape)
                                .clickable { onBack() },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = TextWhite,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "কিবলা কম্পাস",
                                    color = TextWhite,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                GlassBadge(
                                    text = "লাইভ সেন্সর",
                                    color = EmeraldBright,
                                    backgroundColor = Color(0x3310B981)
                                )
                            }
                            Text(
                                text = "মক্কার পবিত্র কাবা শরীফের সঠিক দিকনির্ণয়",
                                color = TextSoftGreen,
                                fontSize = 11.sp
                            )
                        }
                    }

                    // Simulation Mode Toggle Icon
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (isSimulationMode) Color(0x4DF59E0B) else Color(0x2610B981))
                            .border(
                                1.dp,
                                if (isSimulationMode) IslamicGold else Color(0x4034D399),
                                RoundedCornerShape(10.dp)
                            )
                            .clickable {
                                isSimulationMode = !isSimulationMode
                                if (isSimulationMode) {
                                    simulatedAzimuth = compassData.azimuthDegrees
                                }
                            }
                            .padding(horizontal = 8.dp, vertical = 5.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.CompassCalibration,
                                contentDescription = "Calibration",
                                tint = if (isSimulationMode) IslamicGold else EmeraldGlow,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (isSimulationMode) "টেস্ট মোড" else "স্বয়ংক্রিয়",
                                color = if (isSimulationMode) IslamicGold else EmeraldGlow,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // ==================== SCROLLABLE CONTENT ====================
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(10.dp))

                // ALIGNMENT STATUS BANNER
                AlignmentStatusBanner(
                    isAligned = isAligned,
                    normalizedDiff = normalizedDiff,
                    glowAlpha = glowAlpha
                )

                // Flat Warning Banner
                if (!compassData.isFlat && !isSimulationMode) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0x33F59E0B))
                            .border(1.dp, Color(0x80F59E0B), RoundedCornerShape(12.dp))
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.WarningAmber,
                                contentDescription = null,
                                tint = IslamicGold,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "ফোনটি সমতল (flat) রাখুন যাতে কম্পাস নির্ভুলভাবে দিক দেখাতে পারে।",
                                color = IslamicGoldSoft,
                                fontSize = 11.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // ==================== INTERACTIVE COMPASS DIAL ====================
                Box(
                    modifier = Modifier
                        .size(310.dp)
                        .testTag("qibla_compass_dial")
                        .shadow(
                            elevation = if (isAligned) 24.dp else 12.dp,
                            shape = CircleShape,
                            spotColor = if (isAligned) EmeraldBright else Color.Black
                        )
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    Color(0xF0072010),
                                    Color(0xF8030E07),
                                    Color(0xFF010603)
                                )
                            )
                        )
                        .border(
                            width = if (isAligned) 2.5.dp else 1.5.dp,
                            brush = if (isAligned) {
                                Brush.sweepGradient(
                                    listOf(
                                        EmeraldBright,
                                        IslamicGold,
                                        EmeraldBright
                                    )
                                )
                            } else {
                                Brush.sweepGradient(
                                    listOf(
                                        Color(0x6634D399),
                                        Color(0x2210B981),
                                        Color(0x6634D399)
                                    )
                                )
                            },
                            shape = CircleShape
                        )
                        .pointerInput(isSimulationMode) {
                            if (isSimulationMode) {
                                detectDragGestures { _, dragAmount ->
                                    simulatedAzimuth = (simulatedAzimuth + dragAmount.x * 0.4f + 360f) % 360f
                                }
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    // Static / Rotating Compass Graphics Canvas
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawCompassDial(
                            rotationDeg = animatedAzimuth,
                            qiblaBearingDeg = qiblaBearing.toFloat(),
                            isAligned = isAligned
                        )
                    }

                    // Rotating Kaaba Marker overlay at circumference
                    val kaabaAngleRad = Math.toRadians((qiblaBearing - animatedAzimuth - 90.0))
                    val radiusDp = 118.dp
                    val kaabaXDp = radiusDp * cos(kaabaAngleRad).toFloat()
                    val kaabaYDp = radiusDp * sin(kaabaAngleRad).toFloat()

                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .align(Alignment.Center)
                            .offset(x = kaabaXDp, y = kaabaYDp)
                            .clip(CircleShape)
                            .background(if (isAligned) EmeraldBright else IslamicGold)
                            .border(1.5.dp, TextWhite, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Mosque,
                            contentDescription = "Kaaba Marker",
                            tint = Color.Black,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    // Center Glass Pivot Jewel
                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(
                                        if (isAligned) Color(0xCC10B981) else Color(0xAA064E3B),
                                        Color(0xF0021609)
                                    )
                                )
                            )
                            .border(
                                1.5.dp,
                                if (isAligned) EmeraldBright else Color(0x6634D399),
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "${QiblaCalculator.toBengaliDigits(qiblaBearing.toInt())}°",
                                color = if (isAligned) EmeraldGlow else TextWhite,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "কিবলা",
                                color = IslamicGold,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }

                // Simulation slider if in test mode
                AnimatedVisibility(visible = isSimulationMode) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 12.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color(0x33051F10))
                            .border(1.dp, Color(0x4034D399), RoundedCornerShape(14.dp))
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "হাত দিয়ে কম্পাস ঘোরান (সিমুলেটর):",
                                color = TextSoftGreen,
                                fontSize = 11.sp
                            )
                            Text(
                                text = "${QiblaCalculator.toBengaliDigits(simulatedAzimuth.toInt())}°",
                                color = IslamicGold,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Slider(
                            value = simulatedAzimuth,
                            onValueChange = { simulatedAzimuth = it },
                            valueRange = 0f..360f,
                            colors = SliderDefaults.colors(
                                thumbColor = EmeraldBright,
                                activeTrackColor = EmeraldGlow,
                                inactiveTrackColor = Color(0x4034D399)
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // ==================== HUD STATS GRID ====================
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Card 1: Qibla Bearing
                    GlassCard(
                        modifier = Modifier.weight(1f),
                        backgroundColor = Color(0xEE051B0E),
                        borderColor = Color(0x6610B981)
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Explore,
                                    contentDescription = null,
                                    tint = EmeraldBright,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "কিবলার দিক",
                                    color = TextSoftGreen,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${QiblaCalculator.toBengaliDigits(qiblaBearing.toInt())}° পশ্চিম-উত্তর",
                                color = TextWhite,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = QiblaCalculator.getBengaliDirectionName(qiblaBearing),
                                color = IslamicGold,
                                fontSize = 10.sp
                            )
                        }
                    }

                    // Card 2: Current Heading
                    GlassCard(
                        modifier = Modifier.weight(1f),
                        backgroundColor = Color(0xEE051B0E),
                        borderColor = Color(0x6610B981)
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.NearMe,
                                    contentDescription = null,
                                    tint = IslamicGold,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "বর্তমান হেডিং",
                                    color = TextSoftGreen,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${QiblaCalculator.toBengaliDigits(activeAzimuth.toInt())}°",
                                color = TextWhite,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = QiblaCalculator.getBengaliDirectionName(activeAzimuth.toDouble()),
                                color = TextMuted,
                                fontSize = 10.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Card 3: Kaaba Distance
                    GlassCard(
                        modifier = Modifier.weight(1f),
                        backgroundColor = Color(0xEE051B0E),
                        borderColor = Color(0x6610B981)
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Mosque,
                                    contentDescription = null,
                                    tint = IslamicGold,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "কাবার দূরত্ব",
                                    color = TextSoftGreen,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "প্রায় ${QiblaCalculator.toBengaliDigits(distanceKm.toInt())} কি.মি.",
                                color = TextWhite,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "মক্কা মুকাররমা",
                                color = IslamicGoldSoft,
                                fontSize = 10.sp
                            )
                        }
                    }

                    // Card 4: Location District
                    GlassCard(
                        modifier = Modifier.weight(1f),
                        backgroundColor = Color(0xEE051B0E),
                        borderColor = Color(0x6610B981)
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.LocationOn,
                                    contentDescription = null,
                                    tint = EmeraldBright,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "আপনার অবস্থান",
                                    color = TextSoftGreen,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = userSettings.userDistrict,
                                color = TextWhite,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "অক্ষাংশ: ${String.format("%.2f", coordinates.first)}°",
                                color = TextMuted,
                                fontSize = 10.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // ==================== BENGALI INSTRUCTIONS CARD ====================
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color(0xF206190E),
                    borderColor = Color(0x5534D399)
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = IslamicGold,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "কিবলা কম্পাস ব্যবহারের সঠিক নিয়মাবলী",
                                color = IslamicGoldSoft,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        InstructionStepRow(
                            stepNumber = "১",
                            title = "ফোনটি সম্পূর্ণ সমতল (Horizontal) রাখুন",
                            desc = "ফোনটিকে আপনার হাতের তালুতে অথবা মেঝে/টেবিলের সমতলে রাখুন। ফোন হেলে থাকলে কম্পাস ত্রুটিযুক্ত হতে পারে।"
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        InstructionStepRow(
                            stepNumber = "২",
                            title = "চুম্বকীয় ও ধাতব বস্তু থেকে দূরে থাকুন",
                            desc = "কম্পিউটার, স্পিকার বা ধাতব কভার ম্যাগনেটিক সেন্সরে বিচ্যুতি ঘটাতে পারে। অন্তত ২ ফুট দূরত্ব বজায় রাখুন।"
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        InstructionStepRow(
                            stepNumber = "৩",
                            title = "প্রয়োজনে ৮ (Eight) আকারে ক্যালিব্রেট করুন",
                            desc = "কম্পাস স্থির না হলে ফোনটি বাতাসে অনুভূমিকভাবে ইংরেজি '8' এর মতো কয়েকবার ঘোরান।"
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        InstructionStepRow(
                            stepNumber = "৪",
                            title = "সবুজ নির্দেশক ও কাবা আইকন মিলান",
                            desc = "ফোনের উপরের দিকটি সবুজ কাবা মার্কারের সাথে এক রেখায় মিললে কম্পাস ভাইব্রেট করবে এবং সঠিক কিবলামুখী হবেন।"
                        )
                    }
                }

                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}

@Composable
private fun AlignmentStatusBanner(
    isAligned: Boolean,
    normalizedDiff: Double,
    glowAlpha: Float
) {
    val bgColor by animateColorAsState(
        targetValue = if (isAligned) Color(0x4010B981) else Color(0x2B1E293B),
        label = "statusBg"
    )
    val borderColor by animateColorAsState(
        targetValue = if (isAligned) EmeraldBright.copy(alpha = glowAlpha) else Color(0x4034D399),
        label = "statusBorder"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(bgColor)
            .border(1.5.dp, borderColor, RoundedCornerShape(16.dp))
            .padding(horizontal = 14.dp, vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(if (isAligned) EmeraldBright else Color(0x33F59E0B)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isAligned) Icons.Default.CheckCircle else Icons.Default.Navigation,
                    contentDescription = null,
                    tint = if (isAligned) Color.Black else IslamicGold,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                if (isAligned) {
                    Text(
                        text = "মাশাআল্লাহ! আপনি সঠিক কিবলামুখী হয়েছেন",
                        color = EmeraldGlow,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "পবিত্র কাবা শরীফ এখন আপনার ঠিক সামনে। নামাজ শুরু করতে পারেন।",
                        color = TextSoftGreen,
                        fontSize = 11.sp
                    )
                } else {
                    val turnAngle = abs(normalizedDiff).toInt()
                    val turnDirection = if (normalizedDiff > 0) "ডানে" else "বামে"
                    Text(
                        text = "কিবলা পেতে আরও ${QiblaCalculator.toBengaliDigits(turnAngle)}° ${turnDirection} ঘোরান",
                        color = TextWhite,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "ফোনের উপরের প্রান্তটি সবুজ কাবা মার্কারের দিকে লক্ষ্য করুন",
                        color = TextMuted,
                        fontSize = 11.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun InstructionStepRow(
    stepNumber: String,
    title: String,
    desc: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(22.dp)
                .clip(CircleShape)
                .background(Color(0x3310B981))
                .border(1.dp, Color(0x6634D399), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stepNumber,
                color = EmeraldGlow,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = TextWhite,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = desc,
                color = Color(0xCC94A3B8),
                fontSize = 11.sp,
                lineHeight = 15.sp
            )
        }
    }
}

/**
 * Custom DrawScope rendering high precision compass dial:
 * - 360 degree radial ticks
 * - Cardinal directions in Bengali (উ, পূ, দ, প)
 * - North pointer arrow (Red/Gold) and South pointer (Emerald)
 */
private fun DrawScope.drawCompassDial(
    rotationDeg: Float,
    qiblaBearingDeg: Float,
    isAligned: Boolean
) {
    val center = Offset(size.width / 2f, size.height / 2f)
    val radius = size.width / 2f - 14f

    // 1. Draw outer circle ticks
    for (deg in 0 until 360 step 5) {
        val angleRad = Math.toRadians((deg - rotationDeg - 90).toDouble())
        val isMajor = deg % 30 == 0
        val isCardinal = deg % 90 == 0

        val tickLength = when {
            isCardinal -> 14f
            isMajor -> 10f
            else -> 6f
        }

        val startR = radius - tickLength
        val endR = radius

        val startX = (center.x + startR * cos(angleRad)).toFloat()
        val startY = (center.y + startR * sin(angleRad)).toFloat()
        val endX = (center.x + endR * cos(angleRad)).toFloat()
        val endY = (center.y + endR * sin(angleRad)).toFloat()

        val tickColor = when {
            deg == 0 -> Color(0xFFEF4444) // North red tick
            isCardinal -> Color(0xFF34D399)
            isMajor -> Color(0x9934D399)
            else -> Color(0x4034D399)
        }

        drawLine(
            color = tickColor,
            start = Offset(startX, startY),
            end = Offset(endX, endY),
            strokeWidth = if (isCardinal) 2.5f else 1.2f,
            cap = StrokeCap.Round
        )
    }

    // 2. Draw North / South Compass Pointer Needle
    val needleAngleRad = Math.toRadians((-rotationDeg - 90).toDouble())
    val needleLength = radius - 35f

    // North Tip (Pointed Triangle)
    val northTipX = (center.x + needleLength * cos(needleAngleRad)).toFloat()
    val northTipY = (center.y + needleLength * sin(needleAngleRad)).toFloat()

    val perpAngle = needleAngleRad + Math.PI / 2.0
    val baseHalfWidth = 14f
    val base1X = (center.x + baseHalfWidth * cos(perpAngle)).toFloat()
    val base1Y = (center.y + baseHalfWidth * sin(perpAngle)).toFloat()
    val base2X = (center.x - baseHalfWidth * cos(perpAngle)).toFloat()
    val base2Y = (center.y - baseHalfWidth * sin(perpAngle)).toFloat()

    val northPath = Path().apply {
        moveTo(northTipX, northTipY)
        lineTo(base1X, base1Y)
        lineTo(base2X, base2Y)
        close()
    }

    drawPath(
        path = northPath,
        color = if (isAligned) Color(0xFF10B981) else Color(0xFFEF4444)
    )

    // South Tip (Pointed Triangle)
    val southAngleRad = needleAngleRad + Math.PI
    val southTipX = (center.x + needleLength * 0.7f * cos(southAngleRad)).toFloat()
    val southTipY = (center.y + needleLength * 0.7f * sin(southAngleRad)).toFloat()

    val southPath = Path().apply {
        moveTo(southTipX, southTipY)
        lineTo(base1X, base1Y)
        lineTo(base2X, base2Y)
        close()
    }

    drawPath(
        path = southPath,
        color = Color(0x8034D399)
    )

    // 3. Draw Qibla Target Arc / Line to Kaaba
    val qiblaAngleRad = Math.toRadians((qiblaBearingDeg - rotationDeg - 90).toDouble())
    val qiblaLineEndX = (center.x + (radius - 10f) * cos(qiblaAngleRad)).toFloat()
    val qiblaLineEndY = (center.y + (radius - 10f) * sin(qiblaAngleRad)).toFloat()

    drawLine(
        color = if (isAligned) Color(0xFF10B981) else Color(0xFFF59E0B),
        start = center,
        end = Offset(qiblaLineEndX, qiblaLineEndY),
        strokeWidth = if (isAligned) 3f else 1.8f,
        cap = StrokeCap.Round
    )
}

/**
 * Trigger subtle haptic pulse when aligned
 */
private fun triggerHapticFeedback(context: Context) {
    try {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
            val vibrator = vibratorManager?.defaultVibrator
            vibrator?.vibrate(VibrationEffect.createOneShot(120, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            @Suppress("DEPRECATION")
            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator?.vibrate(VibrationEffect.createOneShot(120, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vibrator?.vibrate(120)
            }
        }
    } catch (_: Exception) {
        // Ignored if device lacks vibrator
    }
}
