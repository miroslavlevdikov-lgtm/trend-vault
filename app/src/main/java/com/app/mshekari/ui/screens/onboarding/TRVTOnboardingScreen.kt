package com.app.mshekari.ui.screens.onboarding

import androidx.compose.animation.animateColorAsState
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.app.mshekari.ui.theme.DarkBackground
import com.app.mshekari.ui.theme.PrimaryGreen
import com.app.mshekari.ui.theme.TextSecondary
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.mshekari.ui.screens.splash.WarmParticles
import com.app.mshekari.ui.theme.DarkSurface
import com.app.mshekari.ui.theme.LightGreen
import com.app.mshekari.ui.theme.OrangeDim
import com.app.mshekari.ui.theme.OrangeLight
import com.app.mshekari.ui.theme.TextPrimary
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel
import kotlin.math.absoluteValue
import kotlin.math.cos
import kotlin.math.sin


data class OnboardingPage(val title: String, val description: String, val icon: ImageVector)

@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(onFinish: () -> Unit, viewModel: TRVTOnboardingViewModel = koinViewModel()) {
    val pages = listOf(
        OnboardingPage(
            title = "Discover TrendVault",
            description = "Thousands of premium home goods curated by our design experts, all in one place.",
            icon = Icons.Outlined.ShoppingBag
        ),
        OnboardingPage(
            title = "Expert Curation",
            description = "Every product hand-picked by specialists who know quality from gimmick.",
            icon = Icons.Outlined.Verified
        ),
        OnboardingPage(
            title = "Reserve with One Tap",
            description = "Add favourites to your cart and confirm a reservation in seconds.",
            icon = Icons.Outlined.Inventory2
        ),
        OnboardingPage(
            title = "Track Your Order",
            description = "Know exactly when your purchase arrives, from warehouse to doorstep.",
            icon = Icons.Outlined.LocalShipping
        )
    )

    val pagerState = rememberPagerState(pageCount = { pages.size })
    val coroutineScope = rememberCoroutineScope()
    var startAnimation by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { delay(80); startAnimation = true }

    val inf = rememberInfiniteTransition(label = "onb_ambient")
    val particleDrift by inf.animateFloat(
        0f, 1f, infiniteRepeatable(tween(10000, easing = LinearEasing)), label = "drift"
    )
    val outerRot by inf.animateFloat(
        0f, 360f, infiniteRepeatable(tween(22000, easing = LinearEasing)), label = "or"
    )
    val innerRot by inf.animateFloat(
        360f, 0f, infiniteRepeatable(tween(14000, easing = LinearEasing)), label = "ir"
    )
    val glowPulse by inf.animateFloat(
        0.6f, 1f,
        infiniteRepeatable(tween(2400, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "gp"
    )
    val shimmerNav by inf.animateFloat(
        -1f, 2f, infiniteRepeatable(tween(3000, easing = LinearEasing)), label = "sn"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .align(Alignment.Center)
                .scale(glowPulse * 0.85f)
                .blur(110.dp)
                .background(
                    Brush.radialGradient(
                        listOf(
                            OrangeLight.copy(alpha = 0.75f),
                            PrimaryGreen.copy(alpha = 0.05f),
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

        Column(modifier = Modifier.fillMaxSize()) {

            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) { pageIndex ->
                val offset =
                    (pagerState.currentPage - pageIndex) + pagerState.currentPageOffsetFraction
                VaultPageContent(
                    page = pages[pageIndex],
                    pageOffset = offset,
                    outerRot = outerRot,
                    innerRot = innerRot,
                    glowPulse = glowPulse,
                    isVisible = startAnimation
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                    .background(DarkSurface.copy(alpha = 0.92f))
                    .border(
                        1.dp,
                        Brush.verticalGradient(
                            listOf(PrimaryGreen.copy(alpha = 0.18f), Color.Transparent)
                        ),
                        RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
                    )
            ) {
                val st = shimmerNav.coerceIn(0f, 1f)
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                ) {
                    val x = st * size.width * 1.4f - size.width * 0.2f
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

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 28.dp, vertical = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    VaultDotIndicators(
                        pageCount = pages.size,
                        currentPage = pagerState.currentPage
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (pagerState.currentPage < pages.size - 1) {
                            VaultGhostButton("SKIP") {
                                viewModel.completeOnboarding(); onFinish()
                            }
                            Spacer(Modifier.width(12.dp))
                            VaultFilledButton("NEXT") {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(pagerState.currentPage + 1)
                                }
                            }
                        } else {
                            VaultFilledButton("LET'S GO") {
                                viewModel.completeOnboarding(); onFinish()
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun VaultPageContent(
    page: OnboardingPage,
    pageOffset: Float,
    outerRot: Float,
    innerRot: Float,
    glowPulse: Float,
    isVisible: Boolean
) {
    var started by remember { mutableStateOf(false) }

    val alpha by animateFloatAsState(
        targetValue = if (started) 1f else 0f,
        animationSpec = tween(500), label = "pa"
    )
    val scale by animateFloatAsState(
        targetValue = if (started) 1f else 0.80f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow), label = "ps"
    )
    val slideY by animateFloatAsState(
        targetValue = if (started) 0f else 36f,
        animationSpec = tween(500), label = "py"
    )

    val inf = rememberInfiniteTransition(label = "page_inf")
    val float by inf.animateFloat(
        -6f, 6f,
        infiniteRepeatable(tween(3200, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "pf"
    )
    val breathe by inf.animateFloat(
        1f, 1.06f,
        infiniteRepeatable(tween(1800, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "pb"
    )
    val shimmer by inf.animateFloat(
        -1f, 2f, infiniteRepeatable(tween(2600, easing = LinearEasing)), label = "psh"
    )

    LaunchedEffect(pageOffset) {
        started = if (pageOffset.absoluteValue < 0.5f) {
            delay(100); true
        } else false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp)
            .graphicsLayer {
                translationX = pageOffset * 280f
                this.alpha = (1f - pageOffset.absoluteValue.coerceIn(0f, 1f))
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(210.dp)
                .graphicsLayer { translationY = float }
                .scale(scale)
                .graphicsLayer { this.alpha = alpha }
        ) {
            Box(
                modifier = Modifier
                    .size(210.dp)
                    .blur(28.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            listOf(PrimaryGreen.copy(alpha = glowPulse * 0.20f), Color.Transparent)
                        )
                    )
            )

            Canvas(
                modifier = Modifier
                    .size(190.dp)
                    .rotate(outerRot)
            ) {
                val r = size.minDimension / 2f - 2.dp.toPx()
                for (i in 0 until 30) {
                    val angle = Math.toRadians(i * 12.0).toFloat()
                    val a = if (i % 3 == 0) 0.40f else 0.10f
                    val dr = if (i % 3 == 0) 2.2.dp.toPx() else 1.dp.toPx()
                    drawCircle(
                        color = PrimaryGreen.copy(alpha = a),
                        radius = dr,
                        center = Offset(center.x + r * cos(angle), center.y + r * sin(angle))
                    )
                }
            }
            Canvas(
                modifier = Modifier
                    .size(150.dp)
                    .rotate(innerRot)
            ) {
                drawCircle(
                    color = OrangeDim.copy(alpha = 0.18f),
                    radius = size.minDimension / 2f,
                    style = Stroke(1.dp.toPx())
                )
                for (i in 0 until 4) {
                    val angle = Math.toRadians(i * 90.0 + 45.0).toFloat()
                    val r1 = size.minDimension / 2f - 12.dp.toPx()
                    val r2 = size.minDimension / 2f
                    drawLine(
                        color = PrimaryGreen.copy(alpha = 0.5f),
                        start = Offset(center.x + r1 * cos(angle), center.y + r1 * sin(angle)),
                        end = Offset(center.x + r2 * cos(angle), center.y + r2 * sin(angle)),
                        strokeWidth = 1.5.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }
            }

            Box(
                modifier = Modifier
                    .size(120.dp)
                    .scale(breathe)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            listOf(
                                DarkSurface,
                                OrangeLight.copy(alpha = 0.5f)
                            )
                        )
                    )
                    .border(
                        2.dp,
                        Brush.sweepGradient(
                            listOf(
                                PrimaryGreen.copy(alpha = 0.9f),
                                OrangeDim.copy(alpha = 0.4f),
                                LightGreen.copy(alpha = 0.7f),
                                PrimaryGreen.copy(alpha = 0.3f),
                                PrimaryGreen.copy(alpha = 0.9f)
                            )
                        ),
                        CircleShape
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
                                PrimaryGreen.copy(alpha = 0.07f),
                                Color.Transparent
                            ),
                            startX = x - 40f, endX = x + 40f
                        )
                    )
                }
                Icon(
                    imageVector = page.icon,
                    contentDescription = null,
                    tint = PrimaryGreen,
                    modifier = Modifier.size(52.dp)
                )
            }
        }

        Spacer(Modifier.height(44.dp))

        Text(
            text = page.title.uppercase(),
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 1.5.sp,
            color = TextPrimary,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .graphicsLayer { this.alpha = alpha; translationY = slideY }
        )

        Spacer(Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .width((120 * alpha).dp)
                .height(2.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color.Transparent,
                            PrimaryGreen.copy(alpha = 0.8f),
                            OrangeDim.copy(alpha = 0.6f),
                            Color.Transparent
                        )
                    )
                )
        )

        Spacer(Modifier.height(14.dp))

        Text(
            text = page.description,
            fontSize = 14.sp,
            lineHeight = 22.sp,
            color = TextSecondary.copy(alpha = 0.85f),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .graphicsLayer { this.alpha = alpha * 0.9f; translationY = slideY * 1.2f }
        )
    }
}

@Composable
private fun VaultDotIndicators(pageCount: Int, currentPage: Int) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(pageCount) { i ->
            val selected = currentPage == i
            val size by animateDpAsState(
                targetValue = if (selected) 10.dp else 6.dp,
                animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium),
                label = "ds_$i"
            )
            val color by animateColorAsState(
                targetValue = if (selected) PrimaryGreen else TextSecondary.copy(alpha = 0.25f),
                animationSpec = tween(260),
                label = "dc_$i"
            )
            Box(
                modifier = Modifier
                    .size(size)
                    .clip(RoundedCornerShape(50))
                    .background(color)
            )
        }
    }
}

@Composable
private fun VaultFilledButton(label: String, onClick: () -> Unit) {
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.95f else 1f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy),
        label = "vfbs"
    )
    val inf = rememberInfiniteTransition(label = "vfb_sh")
    val shimmer by inf.animateFloat(
        -1f, 2f, infiniteRepeatable(tween(2400, easing = LinearEasing)), label = "vfsh"
    )

    Box(
        modifier = Modifier
            .height(46.dp)
            .defaultMinSize(minWidth = 120.dp)
            .scale(scale)
            .clip(RoundedCornerShape(50))
            .background(
                Brush.horizontalGradient(listOf(PrimaryGreen, OrangeDim))
            )
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = { pressed = true; tryAwaitRelease(); pressed = false; onClick() }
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
                    startX = x - 50f, endX = x + 50f
                )
            )
        }
        Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = FontWeight.Black,
            letterSpacing = 2.sp,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
    }
}

@Composable
private fun VaultGhostButton(label: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { onClick() }
            .padding(horizontal = 14.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            fontSize = 10.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = 2.sp,
            color = TextSecondary.copy(alpha = 0.6f)
        )
    }
}
