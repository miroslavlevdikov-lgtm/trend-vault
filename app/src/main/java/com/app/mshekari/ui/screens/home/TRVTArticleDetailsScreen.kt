package com.app.mshekari.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.app.mshekari.ui.theme.DarkBackground
import com.app.mshekari.ui.theme.TextSecondary
import org.koin.androidx.compose.koinViewModel
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.app.mshekari.ui.screens.splash.WarmParticles
import com.app.mshekari.ui.theme.DarkSurface
import com.app.mshekari.ui.theme.LightGreen
import com.app.mshekari.ui.theme.OrangeDim
import com.app.mshekari.ui.theme.OrangeLight
import com.app.mshekari.ui.theme.PrimaryGreen
import com.app.mshekari.ui.theme.TextPrimary
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun ArticleDetailsScreen(
    articleId: Int,
    onBackClick: () -> Unit,
    viewModel: TRVTHomeViewModel = koinViewModel()
) {
    val article = remember(articleId) { viewModel.getArticle(articleId) }
    var startAnimation by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { delay(80); startAnimation = true }

    if (article == null) {
        Box(modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground))
        return
    }

    val inf = rememberInfiniteTransition(label = "ad_ambient")
    val particleDrift by inf.animateFloat(
        0f, 1f, infiniteRepeatable(tween(11000, easing = LinearEasing)), label = "drift"
    )
    val glowPulse by inf.animateFloat(
        0.6f, 1f,
        infiniteRepeatable(tween(2600, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "gp"
    )
    val outerRot by inf.animateFloat(
        0f, 360f, infiniteRepeatable(tween(26000, easing = LinearEasing)), label = "or"
    )
    val shimmerBtn by inf.animateFloat(
        -1f, 2f, infiniteRepeatable(tween(2600, easing = LinearEasing)), label = "sb"
    )

    val contentAlpha by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(700, easing = FastOutSlowInEasing), label = "ca"
    )
    val contentOffset by animateFloatAsState(
        targetValue = if (startAnimation) 0f else 36f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow), label = "co"
    )

    Box(modifier = Modifier
        .fillMaxSize()
        .background(DarkBackground)) {

        WarmParticles(phase = particleDrift)

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(360.dp)
                .scale(glowPulse * 0.9f)
                .blur(110.dp)
                .background(
                    Brush.radialGradient(
                        listOf(OrangeLight.copy(alpha = 0.55f), Color.Transparent)
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {

            Box(modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)) {
                AsyncImage(
                    model = article.imageUrl,
                    contentDescription = article.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(bottomStart = 36.dp, bottomEnd = 36.dp))
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(bottomStart = 36.dp, bottomEnd = 36.dp))
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    DarkBackground.copy(alpha = 0.20f),
                                    Color.Transparent,
                                    OrangeLight.copy(alpha = 0.45f)
                                )
                            )
                        )
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(2.dp)
                        .align(Alignment.BottomCenter)
                        .clip(RoundedCornerShape(bottomStart = 36.dp, bottomEnd = 36.dp))
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    Color.Transparent,
                                    PrimaryGreen.copy(alpha = 0.6f),
                                    OrangeDim.copy(alpha = 0.4f),
                                    Color.Transparent
                                )
                            )
                        )
                )
                Canvas(
                    modifier = Modifier
                        .size(140.dp)
                        .align(Alignment.TopEnd)
                        .rotate(outerRot)
                ) {
                    val r = size.minDimension / 2f - 2.dp.toPx()
                    for (i in 0 until 20) {
                        val angle = Math.toRadians(i * 18.0).toFloat()
                        val a = if (i % 4 == 0) 0.35f else 0.10f
                        drawCircle(
                            color = Color.White.copy(alpha = a),
                            radius = if (i % 4 == 0) 2.dp.toPx() else 0.8.dp.toPx(),
                            center = Offset(center.x + r * cos(angle), center.y + r * sin(angle))
                        )
                    }
                    drawCircle(Color.White.copy(alpha = 0.10f), r, style = Stroke(0.8.dp.toPx()))
                }

                WarmBackButton(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(top = 48.dp, start = 20.dp),
                    onClick = onBackClick,
                    ringRot = outerRot
                )
            }

            Column(
                modifier = Modifier
                    .padding(horizontal = 24.dp, vertical = 24.dp)
                    .graphicsLayer { alpha = contentAlpha; translationY = contentOffset }
            ) {

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(PrimaryGreen.copy(alpha = 0.10f))
                        .border(1.dp, PrimaryGreen.copy(alpha = 0.30f), RoundedCornerShape(8.dp))
                        .padding(horizontal = 12.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = "ARTICLE",
                        fontSize = 9.sp,
                        letterSpacing = 2.5.sp,
                        fontWeight = FontWeight.Black,
                        color = PrimaryGreen
                    )
                }

                Spacer(Modifier.height(14.dp))

                Text(
                    text = article.title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Black,
                    color = TextPrimary,
                    lineHeight = 32.sp
                )

                Spacer(Modifier.height(8.dp))

                val divW by animateDpAsState(
                    targetValue = if (startAnimation) 80.dp else 0.dp,
                    animationSpec = tween(700, delayMillis = 300, easing = FastOutSlowInEasing),
                    label = "dw"
                )
                Box(
                    modifier = Modifier
                        .width(divW)
                        .height(2.dp)
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    PrimaryGreen.copy(alpha = 0.9f),
                                    OrangeDim.copy(alpha = 0.5f),
                                    Color.Transparent
                                )
                            )
                        )
                )

                Spacer(Modifier.height(20.dp))

                WarmTextCard(
                    text = article.description,
                    index = 0,
                    delay = 200
                )

                Spacer(Modifier.height(14.dp))

                WarmTextCard(
                    text = "Incorporating these techniques into your daily routine will not only improve your lifestyle but also ensure long-lasting durability for your appliances. By staying up-to-date with modern conveniences, you make thoughtful decisions for a better home.",
                    index = 1,
                    delay = 350
                )

                Spacer(Modifier.height(40.dp))

                Spacer(Modifier.height(16.dp))
                WarmTagStrip(modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun WarmTextCard(text: String, index: Int, delay: Int) {
    val inf = rememberInfiniteTransition(label = "tc_sh_$index")
    val shimmer by inf.animateFloat(
        -1f, 2f,
        infiniteRepeatable(tween(4000 + index * 300, easing = LinearEasing)),
        label = "tcsh$index"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(DarkSurface)
            .border(1.dp, PrimaryGreen.copy(alpha = 0.07f), RoundedCornerShape(16.dp))
            .padding(16.dp)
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
        Spacer(Modifier.height(4.dp))
        Text(
            text = text,
            fontSize = 14.sp,
            color = TextSecondary.copy(alpha = 0.88f),
            lineHeight = 22.sp,
            modifier = Modifier.padding(top = 6.dp)
        )
    }
}

@Composable
private fun WarmReadMoreButton(shimmer: Float) {
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.96f else 1f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy),
        label = "rmbs"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .scale(scale)
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.horizontalGradient(listOf(PrimaryGreen, OrangeDim))
            )
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = { pressed = true; tryAwaitRelease(); pressed = false }
                )
            },
        contentAlignment = Alignment.Center
    ) {
        val st = shimmer.coerceIn(0f, 1f)
        Canvas(modifier = Modifier.matchParentSize()) {
            val x = st * size.width * 1.4f - size.width * 0.2f
            drawRect(
                brush = Brush.horizontalGradient(
                    listOf(Color.Transparent, Color.White.copy(alpha = 0.15f), Color.Transparent),
                    startX = x - 70f, endX = x + 70f
                )
            )
        }
        Text(
            text = "SAVE ARTICLE",
            fontSize = 12.sp,
            fontWeight = FontWeight.Black,
            letterSpacing = 3.sp,
            color = Color.White
        )
    }
}

@Composable
fun WarmBackButton(modifier: Modifier, onClick: () -> Unit, ringRot: Float) {
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.90f else 1f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy),
        label = "wbb"
    )

    Box(
        modifier = modifier
            .size(46.dp)
            .scale(scale),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier
            .matchParentSize()
            .rotate(ringRot * 0.35f)) {
            val r = size.minDimension / 2f - 1.dp.toPx()
            for (i in 0 until 14) {
                val angle = Math.toRadians(i * 360.0 / 14).toFloat()
                drawCircle(
                    color = PrimaryGreen.copy(alpha = if (i % 2 == 0) 0.40f else 0.10f),
                    radius = 1.2.dp.toPx(),
                    center = Offset(center.x + r * cos(angle), center.y + r * sin(angle))
                )
            }
        }

        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(DarkSurface.copy(alpha = 0.92f))
                .border(
                    1.5.dp,
                    Brush.sweepGradient(
                        listOf(
                            PrimaryGreen.copy(alpha = 0.9f),
                            OrangeDim.copy(alpha = 0.35f),
                            LightGreen.copy(alpha = 0.7f),
                            PrimaryGreen.copy(alpha = 0.9f)
                        )
                    ),
                    CircleShape
                )
                .pointerInput(Unit) {
                    detectTapGestures(
                        onPress = { pressed = true; tryAwaitRelease(); pressed = false; onClick() }
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = PrimaryGreen,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun WarmTagStrip(modifier: Modifier = Modifier) {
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
                            PrimaryGreen.copy(alpha = 0.22f)
                        )
                    )
                )
        )
        tags.forEachIndexed { i, tag ->
            Text(
                tag,
                fontSize = 7.sp,
                color = TextSecondary.copy(alpha = 0.45f),
                letterSpacing = 1.sp,
                fontWeight = FontWeight.Medium
            )
            if (i < tags.size - 1) Text(
                "  ·  ",
                fontSize = 7.sp,
                color = PrimaryGreen.copy(alpha = 0.25f)
            )
        }
        Box(
            Modifier
                .weight(1f)
                .height(1.dp)
                .padding(start = 8.dp, end = 24.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            PrimaryGreen.copy(alpha = 0.22f),
                            Color.Transparent
                        )
                    )
                )
        )
    }
}