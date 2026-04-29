package com.app.mshekari.ui.screens.catalog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.app.mshekari.ui.theme.DarkBackground
import com.app.mshekari.ui.theme.DarkSurface
import com.app.mshekari.ui.theme.PrimaryGreen
import com.app.mshekari.ui.theme.TextSecondary
import org.koin.androidx.compose.koinViewModel
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import com.app.mshekari.ui.screens.home.WarmBackButton
import com.app.mshekari.ui.screens.home.WarmTagStrip
import com.app.mshekari.ui.screens.splash.WarmParticles
import com.app.mshekari.ui.theme.OrangeDim
import com.app.mshekari.ui.theme.OrangeLight
import com.app.mshekari.ui.theme.TextPrimary
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun TRVTScreen(
    viewModel: TRVTViewModel = koinViewModel(),
    onBack: () -> Unit,
    onAddToOrder: (Int) -> Unit
) {
    val product by viewModel.product.collectAsState()
    var startAnimation by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { delay(80); startAnimation = true }

    if (product == null) {
        Box(modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)); return
    }
    val prod = product!!

    val inf = rememberInfiniteTransition(label = "pd_ambient")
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
        -1f, 2f, infiniteRepeatable(tween(2800, easing = LinearEasing)), label = "sb"
    )
    val shimmerBar by inf.animateFloat(
        -1f, 2f, infiniteRepeatable(tween(3400, easing = LinearEasing)), label = "sbar"
    )

    val contentAlpha by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(700, easing = FastOutSlowInEasing), label = "ca"
    )
    val contentOffset by animateFloatAsState(
        targetValue = if (startAnimation) 0f else 32f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow), label = "co"
    )

    Box(modifier = Modifier
        .fillMaxSize()
        .background(DarkBackground)) {

        WarmParticles(phase = particleDrift)

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(380.dp)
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
                .padding(bottom = 100.dp)
        ) {

            WarmProductHero(
                imageUrl = prod.imageUrl,
                outerRot = outerRot,
                glowPulse = glowPulse,
                onBack = onBack
            )

            Column(
                modifier = Modifier
                    .padding(horizontal = 24.dp, vertical = 20.dp)
                    .graphicsLayer { alpha = contentAlpha; translationY = contentOffset }
            ) {

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(PrimaryGreen.copy(alpha = 0.10f))
                        .border(1.dp, PrimaryGreen.copy(alpha = 0.28f), RoundedCornerShape(8.dp))
                        .padding(horizontal = 12.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = prod.category.uppercase(),
                        fontSize = 9.sp,
                        letterSpacing = 2.5.sp,
                        fontWeight = FontWeight.Black,
                        color = PrimaryGreen
                    )
                }

                Spacer(Modifier.height(12.dp))

                Text(
                    text = prod.name,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Black,
                    color = TextPrimary,
                    lineHeight = 34.sp
                )

                Spacer(Modifier.height(8.dp))

                val divW by animateDpAsState(
                    targetValue = if (startAnimation) 72.dp else 0.dp,
                    animationSpec = tween(700, delayMillis = 280, easing = FastOutSlowInEasing),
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

                Spacer(Modifier.height(16.dp))

                Text(
                    text = "$${prod.price}",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = (-0.5).sp,
                    color = PrimaryGreen
                )

                Spacer(Modifier.height(28.dp))

                WarmSectionLabel(title = "DESCRIPTION", isVisible = startAnimation, delay = 300)
                Spacer(Modifier.height(10.dp))
                WarmInfoCard(index = 0) {
                    Text(
                        text = prod.description,
                        fontSize = 14.sp,
                        color = TextSecondary.copy(alpha = 0.88f),
                        lineHeight = 22.sp
                    )
                }

                Spacer(Modifier.height(28.dp))

                WarmSectionLabel(title = "SPECIFICATIONS", isVisible = startAnimation, delay = 420)
                Spacer(Modifier.height(10.dp))
                WarmInfoCard(index = 1) {
                    Column {
                        prod.specifications.toList().forEachIndexed { i, (key, value) ->
                            if (i > 0) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(1.dp)
                                        .background(PrimaryGreen.copy(alpha = 0.07f))
                                )
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = key,
                                    fontSize = 12.sp,
                                    color = TextSecondary.copy(alpha = 0.7f),
                                    modifier = Modifier.weight(1f)
                                )
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(OrangeLight.copy(alpha = 0.6f))
                                        .padding(horizontal = 10.dp, vertical = 3.dp)
                                ) {
                                    Text(
                                        text = value,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))
                WarmTagStrip(modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                .background(DarkSurface.copy(alpha = 0.95f))
                .border(
                    1.dp,
                    Brush.verticalGradient(
                        listOf(PrimaryGreen.copy(alpha = 0.20f), Color.Transparent)
                    ),
                    RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
                )
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            val stBar = shimmerBar.coerceIn(0f, 1f)
            Canvas(modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)) {
                val x = stBar * size.width * 1.4f - size.width * 0.2f
                drawRect(
                    brush = Brush.horizontalGradient(
                        listOf(
                            Color.Transparent,
                            PrimaryGreen.copy(alpha = 0.45f),
                            Color.Transparent
                        ),
                        startX = x - 80f, endX = x + 80f
                    )
                )
            }

            var btnPressed by remember { mutableStateOf(false) }
            val btnScale by animateFloatAsState(
                targetValue = if (btnPressed) 0.96f else 1f,
                animationSpec = spring(Spring.DampingRatioMediumBouncy),
                label = "bs"
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .scale(btnScale)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.horizontalGradient(listOf(PrimaryGreen, OrangeDim))
                    )
                    .pointerInput(Unit) {
                        detectTapGestures(
                            onPress = {
                                btnPressed = true; tryAwaitRelease()
                                btnPressed = false; onAddToOrder(prod.id)
                            }
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                val st = shimmerBtn.coerceIn(0f, 1f)
                Canvas(modifier = Modifier.matchParentSize()) {
                    val x = st * size.width * 1.4f - size.width * 0.2f
                    drawRect(
                        brush = Brush.horizontalGradient(
                            listOf(
                                Color.Transparent,
                                Color.White.copy(alpha = 0.15f),
                                Color.Transparent
                            ),
                            startX = x - 80f, endX = x + 80f
                        )
                    )
                }
                Text(
                    text = "RESERVE ITEM",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 3.sp,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
private fun WarmProductHero(
    imageUrl: String,
    outerRot: Float,
    glowPulse: Float,
    onBack: () -> Unit
) {
    Box(modifier = Modifier
        .fillMaxWidth()
        .height(380.dp)) {
        AsyncImage(
            model = imageUrl,
            contentDescription = null,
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
                            DarkBackground.copy(alpha = 0.15f),
                            Color.Transparent,
                            Color.Transparent,
                            OrangeLight.copy(alpha = 0.40f)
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
                            OrangeDim.copy(alpha = 0.35f),
                            Color.Transparent
                        )
                    )
                )
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .align(Alignment.BottomCenter)
                .scale(glowPulse * 0.8f)
                .blur(30.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, PrimaryGreen.copy(alpha = 0.07f))
                    )
                )
        )

        Canvas(
            modifier = Modifier
                .size(150.dp)
                .align(Alignment.TopEnd)
                .rotate(outerRot)
        ) {
            val r = size.minDimension / 2f - 2.dp.toPx()
            for (i in 0 until 22) {
                val angle = Math.toRadians(i * (360.0 / 22)).toFloat()
                val a = if (i % 4 == 0) 0.32f else 0.10f
                drawCircle(
                    color = Color.White.copy(alpha = a),
                    radius = if (i % 4 == 0) 2.dp.toPx() else 0.8.dp.toPx(),
                    center = Offset(center.x + r * cos(angle), center.y + r * sin(angle))
                )
            }
            drawCircle(Color.White.copy(alpha = 0.08f), r, style = Stroke(0.8.dp.toPx()))
        }

        WarmBackButton(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = 48.dp, start = 20.dp),
            onClick = onBack,
            ringRot = outerRot
        )
    }
}

@Composable
fun WarmSectionLabel(title: String, isVisible: Boolean, delay: Int) {
    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(500, delayMillis = delay),
        label = "wsl"
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer { this.alpha = alpha },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontSize = 9.sp,
            letterSpacing = 3.sp,
            fontWeight = FontWeight.Black,
            color = PrimaryGreen.copy(alpha = 0.70f)
        )
        Spacer(Modifier.width(10.dp))
        Box(
            modifier = Modifier
                .weight(1f)
                .height(1.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(PrimaryGreen.copy(alpha = 0.18f), Color.Transparent)
                    )
                )
        )
    }
}


@Composable
private fun WarmInfoCard(index: Int, content: @Composable ColumnScope.() -> Unit) {
    val inf = rememberInfiniteTransition(label = "wic_sh_$index")
    val shimmer by inf.animateFloat(
        -1f, 2f,
        infiniteRepeatable(tween(4200 + index * 300, easing = LinearEasing)),
        label = "wicsh$index"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(DarkSurface)
            .border(1.dp, PrimaryGreen.copy(alpha = 0.07f), RoundedCornerShape(16.dp))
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