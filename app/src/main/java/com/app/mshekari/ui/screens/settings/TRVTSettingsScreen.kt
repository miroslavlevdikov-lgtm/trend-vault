package com.app.mshekari.ui.screens.settings

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.app.mshekari.ui.theme.DarkBackground
import com.app.mshekari.ui.theme.DarkSurface
import com.app.mshekari.ui.theme.PrimaryGreen
import com.app.mshekari.ui.theme.TextSecondary
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.sp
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
    val context = LocalContext.current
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

    Box(modifier = Modifier
        .fillMaxSize()
        .background(DarkBackground)) {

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
                    Canvas(modifier = Modifier
                        .size(110.dp)
                        .rotate(outerRot)) {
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
                    Canvas(modifier = Modifier
                        .size(86.dp)
                        .rotate(innerRot)) {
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
                            Icons.Default.Settings,
                            null,
                            tint = PrimaryGreen,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                Spacer(Modifier.height(18.dp))

                Text(
                    text = "SETTINGS",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 5.sp,
                    color = TextPrimary
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "APP CONFIGURATION",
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

                WarmSettingsInfoCard(
                    isVisible = startAnimation,
                    index = 0
                ) {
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
                                text = "M",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Black,
                                color = PrimaryGreen
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "MSHEKARI",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 2.sp,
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
                        text = "Modern Home Appliances for a better living. We bring technology and efficiency to your doorstep.",
                        fontSize = 13.sp,
                        color = TextSecondary.copy(alpha = 0.85f),
                        lineHeight = 20.sp
                    )
                }

                Spacer(Modifier.height(24.dp))

                WarmSectionLabel(title = "SUPPORT", isVisible = startAnimation, delay = 320)
                Spacer(Modifier.height(10.dp))

                WarmSettingsLinkRow(
                    label = "Contact Support",
                    sublabel = "mshekari.uk",
                    icon = Icons.Default.Info,
                    index = 1,
                    isVisible = startAnimation,
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://mshekari.uk"))
                        context.startActivity(intent)
                    }
                )

                Spacer(Modifier.height(32.dp))
                WarmTagStrip(modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun WarmSettingsInfoCard(
    isVisible: Boolean,
    index: Int,
    content: @Composable ColumnScope.() -> Unit
) {
    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(600, delayMillis = 240 + index * 80), label = "sica$index"
    )
    val offsetY by animateFloatAsState(
        targetValue = if (isVisible) 0f else 20f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow),
        label = "sico$index"
    )
    val inf = rememberInfiniteTransition(label = "sic_sh_$index")
    val shimmer by inf.animateFloat(
        -1f,
        2f,
        infiniteRepeatable(tween(4200 + index * 300, easing = LinearEasing)),
        label = "sicsh$index"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer { this.alpha = alpha; translationY = offsetY }
            .clip(RoundedCornerShape(18.dp))
            .background(DarkSurface)
            .border(1.dp, PrimaryGreen.copy(alpha = 0.07f), RoundedCornerShape(18.dp))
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
                .height(1.5.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            PrimaryGreen.copy(alpha = 0.4f),
                            OrangeDim.copy(alpha = 0.2f),
                            Color.Transparent
                        )
                    )
                )
        )
        Column(modifier = Modifier.padding(16.dp), content = content)
    }
}

@Composable
private fun WarmSettingsLinkRow(
    label: String,
    sublabel: String,
    icon: ImageVector,
    index: Int,
    isVisible: Boolean,
    onClick: () -> Unit
) {
    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(600, delayMillis = 320 + index * 80), label = "slra$index"
    )
    val offsetY by animateFloatAsState(
        targetValue = if (isVisible) 0f else 20f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow),
        label = "slro$index"
    )

    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.97f else 1f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy), label = "slrs"
    )

    val inf = rememberInfiniteTransition(label = "slr_sh_$index")
    val shimmer by inf.animateFloat(
        -1f,
        2f,
        infiniteRepeatable(tween(4000 + index * 200, easing = LinearEasing)),
        label = "slrsh$index"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                this.alpha = alpha; translationY = offsetY; scaleX = scale; scaleY = scale
            }
            .clip(RoundedCornerShape(16.dp))
            .background(DarkSurface)
            .border(1.dp, PrimaryGreen.copy(alpha = 0.07f), RoundedCornerShape(16.dp))
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = { pressed = true; tryAwaitRelease(); pressed = false; onClick() }
                )
            }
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
                .height(1.5.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            PrimaryGreen.copy(alpha = 0.4f),
                            OrangeDim.copy(alpha = 0.2f),
                            Color.Transparent
                        )
                    )
                )
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(PrimaryGreen.copy(alpha = 0.09f))
                    .border(1.dp, PrimaryGreen.copy(alpha = 0.22f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = PrimaryGreen, modifier = Modifier.size(20.dp))
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = label,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    text = sublabel,
                    fontSize = 11.sp,
                    color = PrimaryGreen.copy(alpha = 0.6f)
                )
            }

            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(PrimaryGreen.copy(alpha = 0.08f))
                    .border(1.dp, PrimaryGreen.copy(alpha = 0.18f), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.KeyboardArrowRight,
                    null,
                    tint = PrimaryGreen,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}