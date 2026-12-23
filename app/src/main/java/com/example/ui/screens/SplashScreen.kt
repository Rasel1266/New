package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.GlassButton
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.IslamicGoldSoft
import com.example.ui.theme.TextSoftGreen
import com.example.ui.theme.TextWhite
import com.example.util.AppResourceManager
import com.example.util.BrandLogoBadge
import com.example.util.BrandScaffoldBackground
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(
    onGetStarted: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scale = remember { Animatable(1.0f) }
    val alphaAnim = remember { Animatable(0f) }

    // Auto-transition on time (1.8 seconds) with instant tap-to-skip
    LaunchedEffect(Unit) {
        launch {
            alphaAnim.animateTo(1f, tween(600))
        }
        launch {
            scale.animateTo(1.03f, tween(1800, easing = FastOutSlowInEasing))
        }
        delay(1800)
        onGetStarted()
    }

    BrandScaffoldBackground(
        modifier = modifier
            .fillMaxSize()
            .clickable { onGetStarted() },
        useBlurredAsset = false
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp, vertical = 48.dp)
                .alpha(alphaAnim.value),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top Islamic Calligraphy
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 28.dp)
            ) {
                Text(
                    text = AppResourceManager.BismillahCalligraphy,
                    color = IslamicGoldSoft,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 1.sp,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "পরম করুণাময় অসীম দয়ালু আল্লাহর নামে",
                    color = TextSoftGreen.copy(alpha = 0.85f),
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center
                )
            }

            // Central Branding Floral Emblem
            BrandLogoBadge(
                size = 110.dp,
                showBorderGlow = true
            )

            // Bottom Brand and Get Started
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = AppResourceManager.AppName,
                    color = TextWhite,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "৫ ওয়াক্ত নামাজের সঠিক হিসাব ও আধ্যাত্মিক সঙ্গী",
                    color = TextSoftGreen,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(28.dp))

                GlassButton(
                    text = "শুরু করুন ›",
                    onClick = onGetStarted,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    isPrimary = true,
                    icon = Icons.AutoMirrored.Filled.ArrowForward,
                    testTag = "splash_start_button"
                )

                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "স্বয়ংক্রিয়ভাবে লোড হচ্ছে...",
                    color = Color(0x8894A3B8),
                    fontSize = 11.sp
                )
            }
        }
    }
}
