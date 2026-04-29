package com.app.mshekari.ui.screens.home

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.app.mshekari.ui.theme.DarkBackground
import com.app.mshekari.ui.theme.DarkSurface
import com.app.mshekari.ui.theme.LightGreen
import com.app.mshekari.ui.theme.PrimaryGreen
import com.app.mshekari.ui.theme.TextSecondary
import org.koin.androidx.compose.koinViewModel
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.style.TextOverflow
import com.app.mshekari.ui.screens.splash.WarmParticles
import com.app.mshekari.ui.theme.OrangeDim
import com.app.mshekari.ui.theme.OrangeLight
import com.app.mshekari.ui.theme.TextPrimary
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun HomeScreen(viewModel: TRVTHomeViewModel = koinViewModel(), onArticleClick: (Int) -> Unit = {}) {
    val articles by viewModel.articles.collectAsState()
    var startAnimation by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { delay(80); startAnimation = true }

    val inf = rememberInfiniteTransition(label = "home_ambient")
    val particleDrift by inf.animateFloat(
        0f, 1f, infiniteRepeatable(tween(11000, easing = LinearEasing)), label = "drift"
    )
    val glowPulse by inf.animateFloat(
        0.6f, 1f,
        infiniteRepeatable(tween(2600, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "gp"
    )
    val outerRot by inf.animateFloat(
        0f, 360f, infiniteRepeatable(tween(28000, easing = LinearEasing)), label = "or"
    )

    val headerAlpha by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(700, easing = FastOutSlowInEasing), label = "ha"
    )
    val headerOffset by animateFloatAsState(
        targetValue = if (startAnimation) 0f else -28f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow), label = "ho"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(360.dp)
                .scale(glowPulse * 0.9f)
                .blur(110.dp)
                .background(
                    Brush.radialGradient(
                        listOf(
                            OrangeLight.copy(alpha = 0.70f),
                            PrimaryGreen.copy(alpha = 0.04f),
                            Color.Transparent
                        )
                    )
                )
        )

        WarmParticles(phase = particleDrift)

        Canvas(modifier = Modifier.fillMaxSize()) {
            for (i in 0..8) {
                drawLine(
                    color = PrimaryGreen.copy(alpha = 0.03f),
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
                .padding(bottom = 32.dp)
        ) {

            VaultHomeBanner(
                outerRot = outerRot,
                glowPulse = glowPulse,
                isVisible = startAnimation
            )

            Spacer(Modifier.height(32.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .graphicsLayer { alpha = headerAlpha; translationY = headerOffset },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "CURATED",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 3.sp,
                        color = PrimaryGreen
                    )
                    Text(
                        text = "Design Insights",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextPrimary
                    )
                }
                val divW by animateDpAsState(
                    targetValue = if (startAnimation) 48.dp else 0.dp,
                    animationSpec = tween(700, delayMillis = 200, easing = FastOutSlowInEasing),
                    label = "dw"
                )
                Box(
                    modifier = Modifier
                        .width(divW)
                        .height(2.dp)
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    PrimaryGreen.copy(alpha = 0.8f),
                                    OrangeDim.copy(alpha = 0.4f),
                                    Color.Transparent
                                )
                            )
                        )
                )
            }

            Spacer(Modifier.height(16.dp))

            Column(
                modifier = Modifier.padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                articles.forEachIndexed { index, article ->
                    VaultArticleCard(
                        article = article,
                        index = index,
                        isVisible = startAnimation,
                        onClick = { onArticleClick(article.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun VaultHomeBanner(outerRot: Float, glowPulse: Float, isVisible: Boolean) {
    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(800, easing = FastOutSlowInEasing), label = "ba"
    )
    val offsetY by animateFloatAsState(
        targetValue = if (isVisible) 0f else 30f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow), label = "bo"
    )

    val inf = rememberInfiniteTransition(label = "banner_sh")
    val shimmer by inf.animateFloat(
        -1f, 2f, infiniteRepeatable(tween(3200, easing = LinearEasing)), label = "bsh"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp)
            .padding(top = 52.dp)
            .height(200.dp)
            .graphicsLayer { this.alpha = alpha; translationY = offsetY }
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.linearGradient(
                    listOf(PrimaryGreen, OrangeDim, LightGreen),
                    start = Offset(0f, 0f),
                    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                )
            )
    ) {
        val st = shimmer.coerceIn(0f, 1f)
        Canvas(modifier = Modifier.matchParentSize()) {
            val x = st * size.width * 1.4f - size.width * 0.2f
            drawRect(
                brush = Brush.horizontalGradient(
                    listOf(Color.Transparent, Color.White.copy(alpha = 0.12f), Color.Transparent),
                    startX = x - 80f, endX = x + 80f
                )
            )
        }

        Canvas(
            modifier = Modifier
                .size(160.dp)
                .align(Alignment.TopEnd)
                .rotate(outerRot)
        ) {
            val r = size.minDimension / 2f - 2.dp.toPx()
            for (i in 0 until 24) {
                val angle = Math.toRadians(i * 15.0).toFloat()
                val a = if (i % 3 == 0) 0.30f else 0.10f
                drawCircle(
                    color = Color.White.copy(alpha = a),
                    radius = if (i % 3 == 0) 2.dp.toPx() else 1.dp.toPx(),
                    center = Offset(center.x + r * cos(angle), center.y + r * sin(angle))
                )
            }
            drawCircle(
                color = Color.White.copy(alpha = 0.12f),
                radius = r,
                style = Stroke(1.dp.toPx())
            )
        }

        Box(
            modifier = Modifier
                .size(120.dp)
                .align(Alignment.BottomEnd)
                .offset(x = 30.dp, y = 30.dp)
                .blur(20.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = glowPulse * 0.18f))
        )

        Column(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(28.dp)
        ) {
            Text(
                text = "Welcome to",
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = "TRENDVAULT",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 3.sp
            )
            Spacer(Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .width(48.dp)
                    .height(2.dp)
                    .background(Color.White.copy(alpha = 0.6f))
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Redefine your space.",
                color = Color.White.copy(alpha = 0.75f),
                fontSize = 13.sp,
                fontWeight = FontWeight.Normal
            )
        }
    }
}

@Composable
fun VaultArticleCard(
    article: ArticleCard,
    index: Int,
    isVisible: Boolean,
    onClick: () -> Unit
) {
    var isPressed by remember { mutableStateOf(false) }

    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(600, delayMillis = 180 + index * 90),
        label = "aia$index"
    )
    val scale by animateFloatAsState(
        targetValue = when {
            !isVisible -> 0.90f
            isPressed -> 0.97f
            else -> 1f
        },
        animationSpec = spring(Spring.DampingRatioMediumBouncy),
        label = "ais$index"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale)
            .graphicsLayer { this.alpha = alpha }
            .clip(RoundedCornerShape(16.dp))
            .background(DarkSurface)
            .border(1.dp, PrimaryGreen.copy(alpha = 0.08f), RoundedCornerShape(16.dp))
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = { isPressed = true; tryAwaitRelease(); isPressed = false },
                    onTap = { onClick() }
                )
            }
    ) {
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

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .border(1.dp, PrimaryGreen.copy(alpha = 0.12f), RoundedCornerShape(12.dp))
            ) {
                AsyncImage(
                    model = article.imageUrl,
                    contentDescription = article.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, OrangeLight.copy(alpha = 0.20f))
                            )
                        )
                )
            }

            Spacer(Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = article.title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(5.dp))
                Text(
                    text = article.description,
                    fontSize = 11.sp,
                    color = TextSecondary.copy(alpha = 0.8f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 16.sp
                )
            }

            Spacer(Modifier.width(8.dp))

            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(PrimaryGreen.copy(alpha = 0.10f))
                    .border(1.dp, PrimaryGreen.copy(alpha = 0.22f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.ArrowForward,
                    contentDescription = null,
                    tint = PrimaryGreen,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
fun WarmTagStrip(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        val tags = listOf("SMART LIVING", "PREMIUM", "CURATED")
        tags.forEachIndexed { i, tag ->
            if (i > 0) {
                Box(
                    modifier = Modifier
                        .padding(horizontal = 8.dp)
                        .width(1.dp)
                        .height(10.dp)
                        .background(TextSecondary.copy(alpha = 0.25f))
                )
            }
            Text(
                text = tag,
                fontSize = 7.sp,
                letterSpacing = 2.sp,
                fontWeight = FontWeight.Medium,
                color = TextSecondary.copy(alpha = 0.45f)
            )
        }
    }
}
