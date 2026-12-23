package com.example.util

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.IslamicGold
import com.example.ui.theme.TextSoftGreen
import com.example.ui.theme.TextWhite

/**
 * Centralized Resource Management Utility for Islamic Life Companion (ইসলামিক জীবনসঙ্গী).
 * Handles all core branding assets, user-provided visual themes, and standardized background treatments
 * ensuring a consistent, cohesive Dark Glassmorphism appearance across all screens.
 */
object AppResourceManager {

    // Central Brand Drawables
    @DrawableRes
    val BrandHeroBackground: Int = R.drawable.img_flower_bg

    @DrawableRes
    val BrandBlurredBackground: Int = R.drawable.img_flower_bg_blur

    // String Resources
    const val AppName: String = "ইসলামিক জীবনসঙ্গী"

    @StringRes
    val AppNameRes: Int = R.string.app_name

    const val AppNameBengali: String = "ইসলামিক জীবনসঙ্গী"
    const val AppSubtitleBengali: String = "নামাজ • কুরআন • দোয়া • আমল"
    const val BismillahCalligraphy: String = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ"
}

/**
 * Cohesive Glassmorphism Background Wrapper.
 * Applies the user's high-resolution floral asset with a sophisticated multi-stop
 * obsidian & deep emerald glass overlay across every screen in the application.
 */
@Composable
fun BrandScaffoldBackground(
    modifier: Modifier = Modifier,
    useBlurredAsset: Boolean = true,
    overlayAlpha: Float = 0.82f,
    content: @Composable BoxScope.() -> Unit
) {
    val assetRes = if (useBlurredAsset) {
        AppResourceManager.BrandBlurredBackground
    } else {
        AppResourceManager.BrandHeroBackground
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF010402))
    ) {
        // High-resolution user branding image asset
        Image(
            painter = painterResource(id = assetRes),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Multi-layered Obsidian and Emerald Glass Gradients
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xDF010502),
                            Color(0xEA030F08),
                            Color(0xF6010402)
                        )
                    )
                )
        )

        // Subtle botanical emerald ambient light in top-left corner
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color(0x1F10B981),
                            Color.Transparent
                        ),
                        radius = 900f
                    )
                )
        )

        // Page content
        content()
    }
}

/**
 * Centralized Brand Logo Emblem displaying the photorealistic flower asset
 * in a luxury frosted glass bezel with emerald and gold accents.
 */
@Composable
fun BrandLogoBadge(
    modifier: Modifier = Modifier,
    size: Dp = 56.dp,
    showBorderGlow: Boolean = true,
    onClick: (() -> Unit)? = null
) {
    val clickModifier = if (onClick != null) {
        Modifier.clickable(onClick = onClick)
    } else Modifier

    Box(
        modifier = modifier
            .size(size)
            .shadow(
                elevation = if (showBorderGlow) 12.dp else 4.dp,
                shape = CircleShape,
                spotColor = EmeraldGlow
            )
            .clip(CircleShape)
            .background(Color(0xFF040E07))
            .border(
                width = 1.5.dp,
                brush = Brush.linearGradient(
                    colors = listOf(EmeraldGlow, EmeraldBright, Color(0xFF047857))
                ),
                shape = CircleShape
            )
            .then(clickModifier),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = AppResourceManager.BrandHeroBackground),
            contentDescription = AppResourceManager.AppNameBengali,
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        // Subtle inner ring border for extra depth
        Box(
            modifier = Modifier
                .fillMaxSize()
                .border(1.dp, Color(0x33FFFFFF), CircleShape)
        )
    }
}

/**
 * Standardized Top Bar for sub-screens (Quran, Reports, Duas, Settings)
 * with cohesive Dark Glassmorphism aesthetics.
 */
@Composable
fun GlassTopHeader(
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingActions: (@Composable () -> Unit)? = null
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xCC05140A))
            .border(1.dp, GlassBorder, RoundedCornerShape(20.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (leadingIcon != null) {
                leadingIcon()
                Spacer(modifier = Modifier.width(12.dp))
            } else {
                BrandLogoBadge(size = 38.dp)
                Spacer(modifier = Modifier.width(12.dp))
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = TextWhite,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                if (subtitle != null) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        color = TextSoftGreen,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            if (trailingActions != null) {
                trailingActions()
            }
        }
    }
}
