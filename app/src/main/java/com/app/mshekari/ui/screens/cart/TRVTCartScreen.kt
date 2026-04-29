package com.app.mshekari.ui.screens.cart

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.app.mshekari.data.local.entity.TRVTCartItemEntity
import com.app.mshekari.ui.theme.DarkBackground
import com.app.mshekari.ui.theme.DarkSurface
import com.app.mshekari.ui.theme.ErrorRed
import com.app.mshekari.ui.theme.PrimaryGreen
import com.app.mshekari.ui.theme.TextSecondary
import org.koin.androidx.compose.koinViewModel
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.filled.ShoppingCart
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
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import com.app.mshekari.ui.screens.splash.WarmParticles
import com.app.mshekari.ui.theme.LightGreen
import com.app.mshekari.ui.theme.OrangeDim
import com.app.mshekari.ui.theme.OrangeLight
import com.app.mshekari.ui.theme.TextPrimary
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun CartScreen(viewModel: TRVTCartViewModel = koinViewModel(), onNavigateHome: () -> Unit) {
    val cartItems by viewModel.cartItems.collectAsState()
    val totalAmount by viewModel.totalAmount.collectAsState()
    var showOrderDialog by remember { mutableStateOf(false) }
    var confirmedOrderNumber by remember { mutableStateOf("") }
    var startAnimation by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { delay(80); startAnimation = true }

    if (showOrderDialog) {
        WarmOrderConfirmationDialog(
            orderNumber = confirmedOrderNumber,
            onDismiss = { showOrderDialog = false; onNavigateHome() }
        )
    }

    val inf = rememberInfiniteTransition(label = "cart_ambient")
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
    val shimmerBtn by inf.animateFloat(
        -1f, 2f, infiniteRepeatable(tween(2800, easing = LinearEasing)), label = "sb"
    )
    val shimmerBar by inf.animateFloat(
        -1f, 2f, infiniteRepeatable(tween(3400, easing = LinearEasing)), label = "sbar"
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
                        listOf(OrangeLight.copy(alpha = 0.62f), Color.Transparent)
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

        Column(modifier = Modifier.fillMaxSize()) {

            Column(
                modifier = Modifier
                    .padding(start = 24.dp, end = 24.dp, top = 52.dp, bottom = 4.dp)
                    .graphicsLayer { alpha = headerAlpha; translationY = headerOffset },
                horizontalAlignment = Alignment.Start
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "YOUR CART",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 4.sp,
                        color = TextPrimary
                    )
                    if (cartItems.isNotEmpty()) {
                        Spacer(Modifier.width(10.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(PrimaryGreen.copy(alpha = 0.12f))
                                .border(
                                    1.dp,
                                    PrimaryGreen.copy(alpha = 0.28f),
                                    RoundedCornerShape(8.dp)
                                )
                                .padding(horizontal = 9.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = "${cartItems.size}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 1.sp,
                                color = PrimaryGreen
                            )
                        }
                    }
                }
                Spacer(Modifier.height(6.dp))
                val divW by animateDpAsState(
                    targetValue = if (startAnimation) 64.dp else 0.dp,
                    animationSpec = tween(700, delayMillis = 160), label = "dw"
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
            }

            Spacer(Modifier.height(12.dp))

            if (cartItems.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {

                        Box(contentAlignment = Alignment.Center, modifier = Modifier.size(140.dp)) {
                            Box(
                                modifier = Modifier
                                    .size(140.dp)
                                    .blur(22.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.radialGradient(
                                            listOf(
                                                PrimaryGreen.copy(alpha = glowPulse * 0.15f),
                                                Color.Transparent
                                            )
                                        )
                                    )
                            )
                            Canvas(modifier = Modifier
                                .size(130.dp)
                                .rotate(outerRot)) {
                                val r = size.minDimension / 2f - 2.dp.toPx()
                                for (i in 0 until 28) {
                                    val angle = Math.toRadians(i * (360.0 / 28)).toFloat()
                                    val a = if (i % 3 == 0) 0.35f else 0.09f
                                    drawCircle(
                                        color = PrimaryGreen.copy(alpha = a),
                                        radius = if (i % 3 == 0) 2.dp.toPx() else 1.dp.toPx(),
                                        center = Offset(
                                            center.x + r * cos(angle),
                                            center.y + r * sin(angle)
                                        )
                                    )
                                }
                            }
                            Canvas(modifier = Modifier
                                .size(98.dp)
                                .rotate(innerRot)) {
                                drawCircle(
                                    OrangeDim.copy(alpha = 0.16f),
                                    size.minDimension / 2f,
                                    style = Stroke(1.dp.toPx())
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.radialGradient(
                                            listOf(
                                                DarkSurface,
                                                OrangeLight.copy(alpha = 0.35f)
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
                                    Icons.Default.ShoppingCart,
                                    null,
                                    tint = PrimaryGreen,
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                        }

                        Spacer(Modifier.height(24.dp))
                        Text(
                            text = "YOUR CART IS EMPTY",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 2.sp,
                            color = TextPrimary
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Add items to get started",
                            fontSize = 12.sp,
                            color = TextSecondary.copy(alpha = 0.6f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 8.dp)
                ) {
                    itemsIndexed(cartItems, key = { _, it -> it.id }) { index, item ->
                        WarmCartItemCard(
                            item = item,
                            index = index,
                            isVisible = startAnimation,
                            onRemove = { viewModel.removeItem(item) }
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                        .background(DarkSurface.copy(alpha = 0.96f))
                        .border(
                            1.dp,
                            Brush.verticalGradient(
                                listOf(PrimaryGreen.copy(alpha = 0.22f), Color.Transparent)
                            ),
                            RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
                        )
                        .padding(horizontal = 24.dp, vertical = 20.dp)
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

                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "TOTAL",
                                    fontSize = 9.sp,
                                    letterSpacing = 2.sp,
                                    fontWeight = FontWeight.Black,
                                    color = TextSecondary.copy(alpha = 0.5f)
                                )
                                Text(
                                    text = "$$totalAmount",
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = (-0.5).sp,
                                    color = PrimaryGreen
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(PrimaryGreen.copy(alpha = 0.08f))
                                    .border(
                                        1.dp,
                                        PrimaryGreen.copy(alpha = 0.18f),
                                        RoundedCornerShape(10.dp)
                                    )
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = "${cartItems.size} ITEMS",
                                    fontSize = 10.sp,
                                    letterSpacing = 1.sp,
                                    fontWeight = FontWeight.Black,
                                    color = PrimaryGreen.copy(alpha = 0.8f)
                                )
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        var btnPressed by remember { mutableStateOf(false) }
                        val btnScale by animateFloatAsState(
                            targetValue = if (btnPressed) 0.96f else 1f,
                            animationSpec = spring(Spring.DampingRatioMediumBouncy), label = "cbs"
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .scale(btnScale)
                                .clip(RoundedCornerShape(16.dp))
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(
                                            PrimaryGreen,
                                            OrangeDim
                                        )
                                    )
                                )
                                .pointerInput(Unit) {
                                    detectTapGestures(
                                        onPress = {
                                            btnPressed = true; tryAwaitRelease()
                                            btnPressed = false
                                            viewModel.confirmReservation { orderNum ->
                                                confirmedOrderNumber = orderNum
                                                showOrderDialog = true
                                            }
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
                                text = "CONFIRM RESERVATION",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 2.sp,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun WarmCartItemCard(
    item: TRVTCartItemEntity,
    index: Int,
    isVisible: Boolean,
    onRemove: () -> Unit
) {
    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(500, delayMillis = 150 + index * 70), label = "cia$index"
    )
    val offsetY by animateFloatAsState(
        targetValue = if (isVisible) 0f else 20f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow),
        label = "cio$index"
    )

    val inf = rememberInfiniteTransition(label = "ci_sh_$index")
    val shimmer by inf.animateFloat(
        -1f,
        2f,
        infiniteRepeatable(tween(4000 + index * 200, easing = LinearEasing)),
        label = "cish$index"
    )

    var removePressed by remember { mutableStateOf(false) }
    val removeScale by animateFloatAsState(
        targetValue = if (removePressed) 0.88f else 1f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy), label = "rs"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer { this.alpha = alpha; translationY = offsetY }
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

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(76.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .border(1.dp, PrimaryGreen.copy(alpha = 0.14f), RoundedCornerShape(12.dp))
            ) {
                AsyncImage(
                    model = item.imageUrl,
                    contentDescription = item.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    Color.Transparent,
                                    OrangeLight.copy(alpha = 0.18f)
                                )
                            )
                        )
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 14.dp)
            ) {
                Text(
                    text = item.name,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    maxLines = 2
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "$${item.price}",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 0.3.sp,
                    color = PrimaryGreen
                )
            }

            Box(
                modifier = Modifier
                    .size(36.dp)
                    .scale(removeScale)
                    .clip(CircleShape)
                    .background(ErrorRed.copy(alpha = 0.08f))
                    .border(1.dp, ErrorRed.copy(alpha = 0.22f), CircleShape)
                    .pointerInput(Unit) {
                        detectTapGestures(
                            onPress = {
                                removePressed = true; tryAwaitRelease(); removePressed =
                                false; onRemove()
                            }
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Remove",
                    tint = ErrorRed,
                    modifier = Modifier.size(17.dp)
                )
            }
        }
    }
}

@Composable
fun WarmOrderConfirmationDialog(orderNumber: String, onDismiss: () -> Unit) {
    val inf = rememberInfiniteTransition(label = "dlg_inf")
    val glowPulse by inf.animateFloat(
        0.6f, 1f,
        infiniteRepeatable(tween(2200, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "dgp"
    )
    val outerRot by inf.animateFloat(
        0f, 360f, infiniteRepeatable(tween(20000, easing = LinearEasing)), label = "dor"
    )
    val shimmerDlg by inf.animateFloat(
        -1f, 2f, infiniteRepeatable(tween(3000, easing = LinearEasing)), label = "dsh"
    )

    Dialog(onDismissRequest = onDismiss) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(28.dp))
                .background(DarkBackground)
                .border(
                    1.dp,
                    Brush.sweepGradient(
                        listOf(
                            PrimaryGreen.copy(alpha = 0.6f),
                            OrangeDim.copy(alpha = 0.2f),
                            LightGreen.copy(alpha = 0.5f),
                            PrimaryGreen.copy(alpha = 0.6f)
                        )
                    ),
                    RoundedCornerShape(28.dp)
                )
        ) {
            val st = shimmerDlg.coerceIn(0f, 1f)
            Canvas(modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)) {
                val x = st * size.width * 1.4f - size.width * 0.2f
                drawRect(
                    brush = Brush.horizontalGradient(
                        listOf(
                            Color.Transparent,
                            PrimaryGreen.copy(alpha = 0.5f),
                            Color.Transparent
                        ),
                        startX = x - 60f, endX = x + 60f
                    )
                )
            }

            Column(
                modifier = Modifier.padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.size(90.dp)) {
                    Box(
                        modifier = Modifier
                            .size(90.dp)
                            .blur(16.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    listOf(
                                        PrimaryGreen.copy(alpha = glowPulse * 0.20f),
                                        Color.Transparent
                                    )
                                )
                            )
                    )
                    Canvas(modifier = Modifier
                        .size(80.dp)
                        .rotate(outerRot)) {
                        val r = size.minDimension / 2f - 2.dp.toPx()
                        for (i in 0 until 20) {
                            val angle = Math.toRadians(i * 18.0).toFloat()
                            drawCircle(
                                color = PrimaryGreen.copy(alpha = if (i % 3 == 0) 0.35f else 0.08f),
                                radius = if (i % 3 == 0) 1.8.dp.toPx() else 0.8.dp.toPx(),
                                center = Offset(
                                    center.x + r * cos(angle),
                                    center.y + r * sin(angle)
                                )
                            )
                        }
                    }
                    Box(
                        modifier = Modifier
                            .size(58.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    listOf(
                                        DarkSurface,
                                        OrangeLight.copy(alpha = 0.35f)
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
                        Canvas(modifier = Modifier.size(26.dp)) {
                            val sw = 2.5.dp.toPx()
                            drawLine(
                                color = PrimaryGreen,
                                start = Offset(size.width * 0.18f, size.height * 0.52f),
                                end = Offset(size.width * 0.42f, size.height * 0.76f),
                                strokeWidth = sw, cap = StrokeCap.Round
                            )
                            drawLine(
                                color = PrimaryGreen,
                                start = Offset(size.width * 0.42f, size.height * 0.76f),
                                end = Offset(size.width * 0.82f, size.height * 0.28f),
                                strokeWidth = sw, cap = StrokeCap.Round
                            )
                        }
                    }
                }

                Spacer(Modifier.height(20.dp))

                Text(
                    text = "RESERVATION CONFIRMED",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 2.sp,
                    color = TextPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(6.dp))

                Box(
                    modifier = Modifier
                        .width(60.dp)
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

                Spacer(Modifier.height(16.dp))

                Text(
                    "Your order number is:",
                    fontSize = 12.sp,
                    color = TextSecondary.copy(alpha = 0.7f)
                )
                Spacer(Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(PrimaryGreen.copy(alpha = 0.10f))
                        .border(1.dp, PrimaryGreen.copy(alpha = 0.28f), RoundedCornerShape(10.dp))
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = orderNumber,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 2.sp,
                        color = PrimaryGreen
                    )
                }

                Spacer(Modifier.height(16.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(OrangeLight.copy(alpha = 0.45f))
                        .border(1.dp, PrimaryGreen.copy(alpha = 0.10f), RoundedCornerShape(12.dp))
                        .padding(12.dp)
                ) {
                    Text(
                        text = "Your selected appliances have been reserved. They will be waiting for you in the store for the next 24 hours.",
                        fontSize = 12.sp,
                        color = TextSecondary,
                        lineHeight = 18.sp,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(Modifier.height(20.dp))

                var btnPressed by remember { mutableStateOf(false) }
                val btnScale by animateFloatAsState(
                    if (btnPressed) 0.95f else 1f,
                    spring(Spring.DampingRatioMediumBouncy),
                    label = "dbs"
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .scale(btnScale)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Brush.horizontalGradient(listOf(PrimaryGreen, OrangeDim)))
                        .pointerInput(Unit) {
                            detectTapGestures(onPress = {
                                btnPressed = true; tryAwaitRelease(); btnPressed =
                                false; onDismiss()
                            })
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "EXCELLENT",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 3.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}