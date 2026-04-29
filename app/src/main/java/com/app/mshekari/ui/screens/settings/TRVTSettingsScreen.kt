package com.app.mshekari.ui.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.mshekari.ui.theme.DarkBackground
import com.app.mshekari.ui.theme.DarkSurface
import com.app.mshekari.ui.theme.PrimaryGreen
import com.app.mshekari.ui.theme.TextSecondary
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import com.app.mshekari.ui.screens.catalog.WarmSectionLabel
import com.app.mshekari.ui.screens.home.WarmTagStrip
import com.app.mshekari.ui.screens.splash.WarmParticles
import com.app.mshekari.ui.theme.LightGreen
import com.app.mshekari.ui.theme.OrangeDim
import com.app.mshekari.ui.theme.OrangeLight
import com.app.mshekari.ui.theme.TextPrimary
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun SettingsScreen() {
    var startAnimation by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { delay(80); startAnimation = true }

    val inf = rememberInfiniteTransition(label = "st_ambient")
    val particleDrift by inf.animateFloat(
        0f, 1f, infiniteRepeatable(tween(11000, easing = LinearEasing)), label = "drift"
    )
    val glowPulse by inf.animateFloat(
        0.6f, 1f,
        infiniteRepeatable(tween(2600, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "gp"
    )
    val outerRot by inf.animateFloat(
        0f, 360f, infiniteRepeatable(tween(24000, easing = LinearEasing)), label = "or"
    )
    val innerRot by inf.animateFloat(
        360f, 0f, infiniteRepeatable(tween(15000, easing = LinearEasing)), label = "ir"
    )

    val headerAlpha by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(700), label = "ha"
    )
    val headerOffset by animateFloatAsState(
        targetValue = if (startAnimation) 0f else -24f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow), label = "ho"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {

        WarmParticles(phase = particleDrift)

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
                .scale(glowPulse * 0.9f)
                .blur(110.dp)
                .background(
                    Brush.radialGradient(
                        listOf(
                            OrangeLight.copy(alpha = 0.62f),
                            Color.Transparent
                        )
                    )
                )
        )

        Canvas(modifier = Modifier.fillMaxSize()) {
            for (i in 0..8) {
                drawLine(
                    color = PrimaryGreen.copy(alpha = 0.025f),
                    start = Offset(size.width * i / 8f, 0f),
                    end = Offset(size.width * i / 8f, size.height),
                    strokeWidth = 0.7f
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 52.dp, bottom = 20.dp)
                    .graphicsLayer { alpha = headerAlpha; translationY = headerOffset },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.size(120.dp)) {
                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .blur(20.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    listOf(
                                        PrimaryGreen.copy(alpha = glowPulse * 0.18f),
                                        Color.Transparent
                                    )
                                )
                            )
                    )
                    Canvas(
                        modifier = Modifier
                            .size(110.dp)
                            .rotate(outerRot)
                    ) {
                        val r = size.minDimension / 2f - 2.dp.toPx()
                        for (i in 0 until 28) {
                            val angle = Math.toRadians(i * (360.0 / 28)).toFloat()
                            drawCircle(
                                color = PrimaryGreen.copy(alpha = if (i % 3 == 0) 0.38f else 0.10f),
                                radius = if (i % 3 == 0) 2.dp.toPx() else 1.dp.toPx(),
                                center = Offset(
                                    center.x + r * cos(angle),
                                    center.y + r * sin(angle)
                                )
                            )
                        }
                    }
                    Canvas(
                        modifier = Modifier
                            .size(86.dp)
                            .rotate(innerRot)
                    ) {
                        drawCircle(
                            OrangeDim.copy(alpha = 0.18f),
                            size.minDimension / 2f,
                            style = Stroke(1.dp.toPx())
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(66.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    listOf(
                                        DarkSurface,
                                        OrangeLight.copy(alpha = 0.40f)
                                    )
                                )
                            )
                            .border(
                                1.5.dp,
                                Brush.sweepGradient(
                                    listOf(
                                        PrimaryGreen.copy(0.9f),
                                        OrangeDim.copy(0.4f),
                                        LightGreen.copy(0.7f),
                                        PrimaryGreen.copy(0.9f)
                                    )
                                ),
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Rounded.Storefront,
                            null,
                            tint = PrimaryGreen,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                Spacer(Modifier.height(18.dp))

                Text(
                    text = "SETTINGS",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 5.sp,
                    color = TextPrimary
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "APP PREFERENCES",
                    fontSize = 9.sp,
                    letterSpacing = 3.sp,
                    color = PrimaryGreen.copy(alpha = 0.65f),
                    fontWeight = FontWeight.Medium
                )
                Spacer(Modifier.height(8.dp))
                val divW by animateDpAsState(
                    targetValue = if (startAnimation) 64.dp else 0.dp,
                    animationSpec = tween(700, delayMillis = 200), label = "dw"
                )
                Box(
                    modifier = Modifier
                        .width(divW)
                        .height(2.dp)
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    Color.Transparent,
                                    PrimaryGreen.copy(alpha = 0.8f),
                                    OrangeDim.copy(alpha = 0.5f),
                                    Color.Transparent
                                )
                            )
                        )
                )
            }

            Column(modifier = Modifier.padding(horizontal = 20.dp)) {

                WarmSectionLabel(title = "ABOUT", isVisible = startAnimation, delay = 200)
                Spacer(Modifier.height(10.dp))

                VaultInfoCard(isVisible = startAnimation) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(PrimaryGreen.copy(alpha = 0.10f))
                                .border(1.dp, PrimaryGreen.copy(alpha = 0.24f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "T",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Black,
                                color = PrimaryGreen
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "TrendVault",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 1.sp,
                                color = TextPrimary
                            )
                            Text(
                                text = "Version 1.0.0",
                                fontSize = 11.sp,
                                color = TextSecondary.copy(alpha = 0.65f)
                            )
                        }
                    }

                    Spacer(Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(PrimaryGreen.copy(alpha = 0.07f))
                    )
                    Spacer(Modifier.height(12.dp))

                    Text(
                        text = "Premium home goods curated by design experts. Discover smarter living, one product at a time.",
                        fontSize = 13.sp,
                        color = TextSecondary.copy(alpha = 0.85f),
                        lineHeight = 20.sp
                    )
                }

                Spacer(Modifier.height(32.dp))
                WarmTagStrip(modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun VaultInfoCard(
    isVisible: Boolean,
    content: @Composable ColumnScope.() -> Unit
) {
    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(600, delayMillis = 240), label = "vica"
    )
    val offsetY by animateFloatAsState(
        targetValue = if (isVisible) 0f else 20f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow),
        label = "vico"
    )
    val inf = rememberInfiniteTransition(label = "vic_sh")
    val shimmer by inf.animateFloat(
        -1f, 2f,
        infiniteRepeatable(tween(4200, easing = LinearEasing)),
        label = "vicsh"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer { this.alpha = alpha; translationY = offsetY }
            .clip(RoundedCornerShape(20.dp))
            .background(DarkSurface)
            .border(1.dp, PrimaryGreen.copy(alpha = 0.08f), RoundedCornerShape(20.dp))
    ) {
        val st = shimmer.coerceIn(0f, 1f)
        Canvas(modifier = Modifier.matchParentSize()) {
            val x = st * size.width * 1.4f - size.width * 0.2f
            drawRect(
                brush = Brush.horizontalGradient(
                    listOf(Color.Transparent, PrimaryGreen.copy(alpha = 0.05f), Color.Transparent),
                    startX = x - 60f, endX = x + 60f
                )
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            PrimaryGreen.copy(alpha = 0.55f),
                            OrangeDim.copy(alpha = 0.25f),
                            Color.Transparent
                        )
                    )
                )
        )
        Column(modifier = Modifier.padding(16.dp), content = content)
    }
}
