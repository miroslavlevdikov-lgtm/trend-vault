package com.app.mshekari.ui.screens.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.app.mshekari.ui.theme.DarkBackground
import com.app.mshekari.ui.theme.PrimaryGreen
import kotlinx.coroutines.delay
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.*
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text
import com.app.mshekari.ui.theme.DarkSurface
import com.app.mshekari.ui.theme.LightGreen
import com.app.mshekari.ui.theme.OrangeDim
import com.app.mshekari.ui.theme.OrangeLight
import com.app.mshekari.ui.theme.TextPrimary
import com.app.mshekari.ui.theme.TextSecondary
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.*

@Composable
fun SplashScreen(
    onNavigateToOnboarding: () -> Unit,
    onNavigateToMain: () -> Unit,
    onboardingCompleted: Boolean?
) {
    LaunchedEffect(onboardingCompleted) {
        if (onboardingCompleted != null) {
            delay(3400)
            if (onboardingCompleted) onNavigateToMain() else onNavigateToOnboarding()
        }
    }

    val inf = rememberInfiniteTransition(label = "splash_inf")

    val outerRot by inf.animateFloat(
        0f, 360f,
        infiniteRepeatable(tween(24000, easing = LinearEasing)),
        label = "or"
    )
    val innerRot by inf.animateFloat(
        360f, 0f,
        infiniteRepeatable(tween(16000, easing = LinearEasing)),
        label = "ir"
    )
    val petal1Rot by inf.animateFloat(
        0f, 360f,
        infiniteRepeatable(tween(30000, easing = LinearEasing)),
        label = "p1"
    )
    val glowPulse by inf.animateFloat(
        0.7f, 1f,
        infiniteRepeatable(tween(2200, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "gp"
    )
    val particleDrift by inf.animateFloat(
        0f, 1f,
        infiniteRepeatable(tween(8000, easing = LinearEasing)),
        label = "pd"
    )
    val shimmer by inf.animateFloat(
        -1f, 2f,
        infiniteRepeatable(tween(2800, easing = LinearEasing)),
        label = "sh"
    )
    val breathe by inf.animateFloat(
        1f, 1.06f,
        infiniteRepeatable(tween(3000, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "br"
    )
    val ringDash by inf.animateFloat(
        0f, 1f,
        infiniteRepeatable(tween(5000, easing = LinearEasing)),
        label = "rd"
    )

    val logoAlpha = remember { Animatable(0f) }
    val logoScale = remember { Animatable(0.5f) }
    val logoOffY = remember { Animatable(60f) }
    val lineWidth = remember { Animatable(0f) }
    val tagAlpha = remember { Animatable(0f) }
    val sub1Alpha = remember { Animatable(0f) }
    val sub2Alpha = remember { Animatable(0f) }

    LaunchedEffect(true) {
        launch { logoAlpha.animateTo(1f, tween(800, easing = FastOutSlowInEasing)) }
        launch { logoOffY.animateTo(0f, tween(900, easing = FastOutSlowInEasing)) }
        launch {
            logoScale.animateTo(1f, spring(Spring.DampingRatioLowBouncy, Spring.StiffnessLow))
        }
        launch { delay(500); lineWidth.animateTo(1f, tween(700)) }
        launch { delay(700); sub1Alpha.animateTo(1f, tween(600)) }
        launch { delay(900); sub2Alpha.animateTo(1f, tween(600)) }
        launch { delay(1100); tagAlpha.animateTo(1f, tween(500)) }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground),
        contentAlignment = Alignment.Center
    ) {

        Box(
            modifier = Modifier
                .size(500.dp)
                .scale(glowPulse * 0.9f)
                .blur(100.dp)
                .background(
                    Brush.radialGradient(
                        listOf(
                            OrangeLight.copy(alpha = 0.85f),
                            PrimaryGreen.copy(alpha = 0.08f),
                            Color.Transparent
                        )
                    ),
                    CircleShape
                )
        )

        Canvas(modifier = Modifier.fillMaxSize()) {
            drawWarmGrid(ringDash)
        }

        WarmParticles(phase = particleDrift)

        Canvas(
            modifier = Modifier
                .size(320.dp)
                .rotate(petal1Rot)
        ) {
            drawPetalRing(
                count = 8,
                radius = size.minDimension / 2f - 20.dp.toPx(),
                petalSize = 10.dp.toPx(),
                color = PrimaryGreen.copy(alpha = 0.12f)
            )
        }

        Canvas(modifier = Modifier
            .size(280.dp)
            .rotate(outerRot)) {
            drawDashedOrbit(
                radius = size.minDimension / 2f - 4.dp.toPx(),
                color = OrangeDim.copy(alpha = 0.22f),
                dashLen = 12.dp.toPx(),
                gapLen = 8.dp.toPx(),
                strokeW = 1.2.dp.toPx()
            )
            for (i in 0 until 6) {
                val angle = Math.toRadians(i * 60.0).toFloat()
                val r = size.minDimension / 2f - 4.dp.toPx()
                drawCircle(
                    color = PrimaryGreen.copy(alpha = 0.45f),
                    radius = 3.dp.toPx(),
                    center = Offset(center.x + r * cos(angle), center.y + r * sin(angle))
                )
            }
        }
        Canvas(modifier = Modifier
            .size(220.dp)
            .rotate(innerRot)) {
            drawDashedOrbit(
                radius = size.minDimension / 2f - 4.dp.toPx(),
                color = LightGreen.copy(alpha = 0.18f),
                dashLen = 8.dp.toPx(),
                gapLen = 6.dp.toPx(),
                strokeW = 0.8.dp.toPx()
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.graphicsLayer {
                translationY = logoOffY.value
                alpha = logoAlpha.value
                scaleX = logoScale.value
                scaleY = logoScale.value
            }
        ) {

            WarmMedallion(
                shimmer = shimmer,
                glowPulse = glowPulse,
                breathe = breathe,
                outerRot = outerRot * 0.3f
            )

            Spacer(Modifier.height(36.dp))

            Text(
                text = "MSHEKARI",
                fontSize = 38.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 8.sp,
                color = TextPrimary,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .width((180 * lineWidth.value).dp)
                    .height(2.dp)
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                Color.Transparent,
                                PrimaryGreen.copy(alpha = 0.9f),
                                OrangeDim.copy(alpha = 0.7f),
                                Color.Transparent
                            )
                        )
                    )
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text = "PREMIUM HOME GOODS",
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 3.sp,
                color = TextSecondary.copy(alpha = sub1Alpha.value),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = "CURATED WITH CARE",
                fontSize = 8.sp,
                fontWeight = FontWeight.Normal,
                letterSpacing = 2.sp,
                color = PrimaryGreen.copy(alpha = sub2Alpha.value * 0.7f),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(40.dp))

            WarmLoadingDots(alpha = tagAlpha.value)
        }

        WarmTagStrip(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(bottom = 48.dp)
                .graphicsLayer { alpha = tagAlpha.value }
        )
    }
}

@Composable
private fun WarmMedallion(
    shimmer: Float,
    glowPulse: Float,
    breathe: Float,
    outerRot: Float
) {
    Box(contentAlignment = Alignment.Center, modifier = Modifier.size(170.dp)) {

        Box(
            modifier = Modifier
                .size(170.dp)
                .blur(24.dp)
                .background(
                    Brush.radialGradient(
                        listOf(PrimaryGreen.copy(alpha = glowPulse * 0.28f), Color.Transparent)
                    ),
                    CircleShape
                )
        )

        Canvas(modifier = Modifier
            .size(150.dp)
            .rotate(outerRot)) {
            val r = size.minDimension / 2f - 2.dp.toPx()
            for (i in 0 until 36) {
                val angle = Math.toRadians(i * 10.0).toFloat()
                val alpha = if (i % 3 == 0) 0.45f else 0.12f
                val dotR = if (i % 3 == 0) 2.2.dp.toPx() else 1.dp.toPx()
                drawCircle(
                    color = PrimaryGreen.copy(alpha = alpha),
                    radius = dotR,
                    center = Offset(center.x + r * cos(angle), center.y + r * sin(angle))
                )
            }
        }

        Canvas(modifier = Modifier.size(130.dp)) {
            drawCircle(
                color = OrangeDim.copy(alpha = 0.20f),
                radius = size.minDimension / 2f,
                style = Stroke(width = 1.dp.toPx())
            )
            for (i in 0 until 4) {
                val angle = Math.toRadians(i * 90.0 + 45.0).toFloat()
                val inner = size.minDimension / 2f - 14.dp.toPx()
                val outer = size.minDimension / 2f
                drawLine(
                    color = PrimaryGreen.copy(alpha = 0.55f),
                    start = Offset(center.x + inner * cos(angle), center.y + inner * sin(angle)),
                    end = Offset(center.x + outer * cos(angle), center.y + outer * sin(angle)),
                    strokeWidth = 1.5.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
        }

        Box(
            modifier = Modifier
                .size(104.dp)
                .scale(breathe)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        listOf(DarkSurface, OrangeLight.copy(alpha = 0.4f))
                    )
                )
                .then(
                    Modifier.border(
                        width = 2.dp,
                        brush = Brush.sweepGradient(
                            listOf(
                                PrimaryGreen.copy(alpha = 0.9f),
                                OrangeDim.copy(alpha = 0.4f),
                                LightGreen.copy(alpha = 0.8f),
                                PrimaryGreen.copy(alpha = 0.3f),
                                PrimaryGreen.copy(alpha = 0.9f)
                            )
                        ),
                        shape = CircleShape
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            val shimmerT = shimmer.coerceIn(0f, 1f)
            Canvas(modifier = Modifier.matchParentSize()) {
                val x = shimmerT * size.width * 1.6f - size.width * 0.3f
                drawRect(
                    brush = Brush.horizontalGradient(
                        listOf(
                            Color.Transparent,
                            PrimaryGreen.copy(alpha = 0.08f),
                            Color.Transparent
                        ),
                        startX = x - 40f, endX = x + 40f
                    )
                )
            }

            Canvas(modifier = Modifier.size(52.dp)) {
                val w = size.width
                val h = size.height
                val sw = 5.dp.toPx()

                val mPath = Path().apply {
                    moveTo(w * 0.08f, h * 0.85f)
                    lineTo(w * 0.08f, h * 0.15f)
                    lineTo(w * 0.50f, h * 0.55f)
                    lineTo(w * 0.92f, h * 0.15f)
                    lineTo(w * 0.92f, h * 0.85f)
                }
                drawPath(
                    path = mPath,
                    color = PrimaryGreen.copy(alpha = 0.18f),
                    style = Stroke(
                        width = sw + 6.dp.toPx(),
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round
                    )
                )
                drawPath(
                    path = mPath,
                    brush = Brush.linearGradient(
                        listOf(PrimaryGreen, OrangeDim),
                        start = Offset(0f, 0f), end = Offset(w, h)
                    ),
                    style = Stroke(width = sw, cap = StrokeCap.Round, join = StrokeJoin.Round)
                )
            }
        }
    }
}

@Composable
fun WarmParticles(phase: Float) {
    val particles = remember {
        List(60) {
            Triple(
                kotlin.random.Random.nextFloat(),
                kotlin.random.Random.nextFloat(),
                kotlin.random.Random.nextFloat()
            )
        }
    }
    Canvas(modifier = Modifier.fillMaxSize()) {
        particles.forEach { (xFrac, yFrac, speed) ->
            val x = xFrac * size.width
            val y = ((yFrac + phase * speed * 0.4f) % 1f) * size.height
            val a = (sin(phase * 2 * PI.toFloat() + xFrac * 8f) * 0.5f + 0.5f) * 0.18f + 0.03f

            val color = if (speed > 0.5f) PrimaryGreen else OrangeDim

            if (speed > 0.7f) {
                val s = (speed * 4f).dp.toPx()
                val diamond = Path().apply {
                    moveTo(x, y - s)
                    lineTo(x + s * 0.6f, y)
                    lineTo(x, y + s)
                    lineTo(x - s * 0.6f, y)
                    close()
                }
                drawPath(diamond, color.copy(alpha = a))
            } else {
                drawCircle(color.copy(alpha = a), (0.8f + speed * 1.6f).dp.toPx(), Offset(x, y))
            }
        }
    }
}

@Composable
private fun WarmLoadingDots(alpha: Float) {
    val inf = rememberInfiniteTransition(label = "wd")
    androidx.compose.foundation.layout.Row(
        horizontalArrangement = Arrangement.spacedBy(7.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.graphicsLayer { this.alpha = alpha }
    ) {
        repeat(3) { i ->
            val dotScale by inf.animateFloat(
                0.5f, 1f,
                infiniteRepeatable(
                    tween(500, delayMillis = i * 150, easing = FastOutSlowInEasing),
                    RepeatMode.Reverse
                ),
                label = "wd_$i"
            )
            val dotColor = when (i) {
                0 -> PrimaryGreen
                1 -> OrangeDim
                else -> LightGreen
            }
            Box(
                modifier = Modifier
                    .size(5.dp)
                    .scale(dotScale)
                    .clip(CircleShape)
                    .background(dotColor.copy(alpha = 0.7f))
            )
        }
    }
}

@Composable
private fun WarmTagStrip(modifier: Modifier = Modifier) {
    val tags = listOf("HOME", "LIVING", "STYLE", "COMFORT", "LUXURY")
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .weight(1f)
                .height(1.dp)
                .padding(start = 24.dp, end = 8.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color.Transparent,
                            PrimaryGreen.copy(alpha = 0.25f)
                        )
                    )
                )
        )
        tags.forEachIndexed { i, tag ->
            Text(
                tag,
                fontSize = 7.sp,
                color = TextSecondary.copy(alpha = 0.5f),
                letterSpacing = 1.sp,
                fontWeight = FontWeight.Medium
            )
            if (i < tags.size - 1) {
                Text("  ·  ", fontSize = 7.sp, color = PrimaryGreen.copy(alpha = 0.3f))
            }
        }
        Box(
            Modifier
                .weight(1f)
                .height(1.dp)
                .padding(start = 8.dp, end = 24.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            PrimaryGreen.copy(alpha = 0.25f),
                            Color.Transparent
                        )
                    )
                )
        )
    }
}

private fun DrawScope.drawWarmGrid(phase: Float) {
    val cols = 8
    val rows = 6
    val scroll = phase * (size.height / rows)

    for (i in 0..cols) {
        val x = size.width * i / cols
        drawLine(
            color = PrimaryGreen.copy(alpha = 0.04f),
            start = Offset(x, 0f),
            end = Offset(x, size.height),
            strokeWidth = 0.8f
        )
    }
    for (i in 0..rows) {
        val t = (i / rows.toFloat() + scroll / size.height) % 1f
        val y = t * size.height
        drawLine(
            color = OrangeDim.copy(alpha = (0.03f + t * 0.04f).coerceIn(0f, 0.07f)),
            start = Offset(0f, y),
            end = Offset(size.width, y),
            strokeWidth = 0.8f
        )
    }
}

private fun DrawScope.drawDashedOrbit(
    radius: Float,
    color: Color,
    dashLen: Float,
    gapLen: Float,
    strokeW: Float
) {
    val circumference = 2f * PI.toFloat() * radius
    val segmentLen = dashLen + gapLen
    val segments = (circumference / segmentLen).toInt()
    for (i in 0 until segments) {
        val startAngle = Math.toRadians(i * 360.0 / segments).toFloat()
        val endAngle = startAngle + (dashLen / radius)
        drawArc(
            color = color,
            startAngle = Math.toDegrees(startAngle.toDouble()).toFloat(),
            sweepAngle = Math.toDegrees(endAngle.toDouble() - startAngle.toDouble()).toFloat(),
            useCenter = false,
            style = Stroke(width = strokeW, cap = StrokeCap.Round),
            topLeft = Offset(center.x - radius, center.y - radius),
            size = androidx.compose.ui.geometry.Size(radius * 2, radius * 2)
        )
    }
}

private fun DrawScope.drawPetalRing(
    count: Int,
    radius: Float,
    petalSize: Float,
    color: Color
) {
    for (i in 0 until count) {
        val angle = Math.toRadians(i * 360.0 / count).toFloat()
        val cx = center.x + radius * cos(angle)
        val cy = center.y + radius * sin(angle)
        rotate(Math.toDegrees(angle.toDouble()).toFloat() + 90f, pivot = Offset(cx, cy)) {
            val petal = Path().apply {
                moveTo(cx, cy - petalSize)
                cubicTo(
                    cx + petalSize * 0.5f, cy - petalSize * 0.5f,
                    cx + petalSize * 0.5f, cy + petalSize * 0.5f,
                    cx, cy + petalSize
                )
                cubicTo(
                    cx - petalSize * 0.5f, cy + petalSize * 0.5f,
                    cx - petalSize * 0.5f, cy - petalSize * 0.5f,
                    cx, cy - petalSize
                )
                close()
            }
            drawPath(petal, color)
        }
    }
}