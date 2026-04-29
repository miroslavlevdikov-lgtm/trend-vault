package com.app.mshekari.ui.screens.orders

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Warning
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.app.mshekari.data.local.entity.TRVTOrderEntity
import com.app.mshekari.ui.theme.DarkBackground
import com.app.mshekari.ui.theme.DarkSurface
import com.app.mshekari.ui.theme.ErrorRed
import com.app.mshekari.ui.theme.PrimaryGreen
import com.app.mshekari.ui.theme.TextSecondary
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.serialization.json.Json
import org.koin.androidx.compose.koinViewModel
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Warning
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
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.app.mshekari.ui.screens.splash.WarmParticles
import com.app.mshekari.ui.theme.LightGreen
import com.app.mshekari.ui.theme.OrangeDim
import com.app.mshekari.ui.theme.OrangeLight
import com.app.mshekari.ui.theme.TextPrimary
import kotlinx.coroutines.delay
import java.util.*
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun OrdersScreen(viewModel: TRVTOrdersViewModel = koinViewModel()) {
    val orders by viewModel.orders.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }
    var orderToDelete by remember { mutableStateOf<TRVTOrderEntity?>(null) }
    var startAnimation by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { delay(80); startAnimation = true }

    val inf = rememberInfiniteTransition(label = "ord_ambient")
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

    if (showDeleteDialog && orderToDelete != null) {
        WarmDeleteDialog(
            orderNumber = orderToDelete!!.orderNumber,
            onConfirm = { viewModel.deleteOrder(orderToDelete!!); showDeleteDialog = false },
            onDismiss = { showDeleteDialog = false }
        )
    }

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

        Column(modifier = Modifier.fillMaxSize()) {

            Column(
                modifier = Modifier
                    .padding(start = 24.dp, end = 24.dp, top = 52.dp, bottom = 4.dp)
                    .graphicsLayer { alpha = headerAlpha; translationY = headerOffset }
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "ORDER HISTORY",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 3.sp,
                        color = TextPrimary
                    )
                    if (orders.isNotEmpty()) {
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
                                text = "${orders.size}",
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

            if (orders.isEmpty()) {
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
                                    drawCircle(
                                        color = PrimaryGreen.copy(alpha = if (i % 3 == 0) 0.35f else 0.09f),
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
                                    Icons.Default.History,
                                    null,
                                    tint = PrimaryGreen,
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                        }
                        Spacer(Modifier.height(22.dp))
                        Text(
                            text = "NO ORDERS YET",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 2.sp,
                            color = TextPrimary
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Your past reservations will appear here",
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
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    itemsIndexed(orders, key = { _, o -> o.orderNumber }) { index, order ->
                        WarmOrderCard(
                            order = order,
                            index = index,
                            isVisible = startAnimation,
                            onDeleteClick = {
                                orderToDelete = it
                                showDeleteDialog = true
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun WarmOrderCard(
    order: TRVTOrderEntity,
    index: Int,
    isVisible: Boolean,
    onDeleteClick: (TRVTOrderEntity) -> Unit
) {
    val dateString = remember(order.dateMillis) {
        SimpleDateFormat(
            "dd MMM yyyy  ·  HH:mm",
            Locale.getDefault()
        ).format(Date(order.dateMillis))
    }
    val itemsSummary = remember(order.itemsJson) {
        try {
            Json.decodeFromString<List<String>>(order.itemsJson).joinToString(", ")
        } catch (e: Exception) {
            "Items details unavailable"
        }
    }

    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(500, delayMillis = 150 + index * 70), label = "oca$index"
    )
    val offsetY by animateFloatAsState(
        targetValue = if (isVisible) 0f else 20f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow),
        label = "oco$index"
    )

    val inf = rememberInfiniteTransition(label = "oc_sh_$index")
    val shimmer by inf.animateFloat(
        -1f,
        2f,
        infiniteRepeatable(tween(4000 + index * 220, easing = LinearEasing)),
        label = "ocsh$index"
    )

    var deletePressed by remember { mutableStateOf(false) }
    val deleteScale by animateFloatAsState(
        targetValue = if (deletePressed) 0.88f else 1f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy), label = "ds"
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
                            PrimaryGreen.copy(alpha = 0.45f),
                            OrangeDim.copy(alpha = 0.22f),
                            Color.Transparent
                        )
                    )
                )
        )

        Column(modifier = Modifier.padding(14.dp)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(PrimaryGreen.copy(alpha = 0.09f))
                        .border(1.dp, PrimaryGreen.copy(alpha = 0.22f), RoundedCornerShape(8.dp))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "#${order.orderNumber}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.sp,
                        color = PrimaryGreen
                    )
                }

                Spacer(Modifier.weight(1f))

                Text(
                    text = "$${order.totalAmount}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 0.3.sp,
                    color = PrimaryGreen
                )

                Spacer(Modifier.width(10.dp))

                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .scale(deleteScale)
                        .clip(CircleShape)
                        .background(ErrorRed.copy(alpha = 0.07f))
                        .border(1.dp, ErrorRed.copy(alpha = 0.20f), CircleShape)
                        .pointerInput(Unit) {
                            detectTapGestures(
                                onPress = {
                                    deletePressed = true; tryAwaitRelease(); deletePressed =
                                    false; onDeleteClick(order)
                                }
                            )
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Delete,
                        null,
                        tint = ErrorRed,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(PrimaryGreen.copy(alpha = 0.06f))
            )

            Spacer(Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(OrangeLight.copy(alpha = 0.50f))
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            ) {
                Text(
                    text = dateString,
                    fontSize = 10.sp,
                    color = TextSecondary,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.Top) {
                Text(
                    text = "ITEMS",
                    fontSize = 8.sp,
                    letterSpacing = 1.5.sp,
                    fontWeight = FontWeight.Black,
                    color = PrimaryGreen.copy(alpha = 0.55f),
                    modifier = Modifier.padding(top = 2.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = itemsSummary,
                    fontSize = 12.sp,
                    color = TextPrimary.copy(alpha = 0.85f),
                    lineHeight = 18.sp,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun WarmDeleteDialog(
    orderNumber: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    val inf = rememberInfiniteTransition(label = "dd_inf")
    val shimmerDlg by inf.animateFloat(
        -1f, 2f, infiniteRepeatable(tween(3000, easing = LinearEasing)), label = "ddsh"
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
                            ErrorRed.copy(0.4f),
                            OrangeDim.copy(0.15f),
                            ErrorRed.copy(0.4f)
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
                        listOf(Color.Transparent, ErrorRed.copy(alpha = 0.35f), Color.Transparent),
                        startX = x - 60f, endX = x + 60f
                    )
                )
            }

            Column(
                modifier = Modifier.padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(ErrorRed.copy(alpha = 0.08f))
                        .border(1.dp, ErrorRed.copy(alpha = 0.25f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Warning,
                        null,
                        tint = ErrorRed,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Spacer(Modifier.height(16.dp))

                Text(
                    text = "DELETE ORDER?",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 2.sp,
                    color = TextPrimary
                )

                Spacer(Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(1.5.dp)
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    Color.Transparent,
                                    ErrorRed.copy(alpha = 0.6f),
                                    Color.Transparent
                                )
                            )
                        )
                )
                Spacer(Modifier.height(12.dp))

                Text(
                    text = "Are you sure you want to delete Order #$orderNumber? This action cannot be undone.",
                    fontSize = 13.sp,
                    color = TextSecondary.copy(alpha = 0.8f),
                    textAlign = TextAlign.Center,
                    lineHeight = 20.sp
                )

                Spacer(Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    var cancelPressed by remember { mutableStateOf(false) }
                    val cancelScale by animateFloatAsState(
                        if (cancelPressed) 0.95f else 1f,
                        spring(Spring.DampingRatioMediumBouncy),
                        label = "cs"
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .scale(cancelScale)
                            .clip(RoundedCornerShape(12.dp))
                            .background(DarkSurface)
                            .border(
                                1.dp,
                                PrimaryGreen.copy(alpha = 0.22f),
                                RoundedCornerShape(12.dp)
                            )
                            .pointerInput(Unit) {
                                detectTapGestures(onPress = {
                                    cancelPressed = true; tryAwaitRelease(); cancelPressed =
                                    false; onDismiss()
                                })
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "CANCEL",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 2.sp,
                            color = PrimaryGreen
                        )
                    }

                    var deletePressed by remember { mutableStateOf(false) }
                    val deleteScale by animateFloatAsState(
                        if (deletePressed) 0.95f else 1f,
                        spring(Spring.DampingRatioMediumBouncy),
                        label = "ds"
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .scale(deleteScale)
                            .clip(RoundedCornerShape(12.dp))
                            .background(ErrorRed)
                            .pointerInput(Unit) {
                                detectTapGestures(onPress = {
                                    deletePressed = true; tryAwaitRelease(); deletePressed =
                                    false; onConfirm()
                                })
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "DELETE",
                            fontSize = 11.sp,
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