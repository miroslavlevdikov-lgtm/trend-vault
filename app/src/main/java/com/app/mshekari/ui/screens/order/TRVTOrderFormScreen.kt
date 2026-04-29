package com.app.mshekari.ui.screens.order

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.mshekari.ui.theme.DarkBackground
import com.app.mshekari.ui.theme.DarkSurface
import com.app.mshekari.ui.theme.PrimaryGreen
import com.app.mshekari.ui.theme.TextSecondary
import org.koin.androidx.compose.koinViewModel
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import com.app.mshekari.ui.screens.catalog.WarmSectionLabel
import com.app.mshekari.ui.screens.home.WarmBackButton
import com.app.mshekari.ui.screens.home.WarmTagStrip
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
fun OrderFormScreen(
    viewModel: TRVTOrderFormViewModel = koinViewModel(),
    onBack: () -> Unit,
    onAddedToCart: () -> Unit
) {
    val name by viewModel.customerName.collectAsState()
    val phone by viewModel.customerPhone.collectAsState()

    var startAnimation by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(80); startAnimation = true }

    val isFormValid = name.isNotBlank() && phone.isNotBlank()

    val inf = rememberInfiniteTransition(label = "of_ambient")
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
        -1f, 2f, infiniteRepeatable(tween(2600, easing = LinearEasing)), label = "sb"
    )

    val headerAlpha by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(700, easing = FastOutSlowInEasing), label = "ha"
    )
    val headerOffset by animateFloatAsState(
        targetValue = if (startAnimation) 0f else -24f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow), label = "ho"
    )

    val focusManager = LocalFocusManager.current

    Box(modifier = Modifier
        .fillMaxSize()
        .background(DarkBackground)
        .pointerInput(Unit) {
            detectTapGestures(onTap = {
                focusManager.clearFocus()
            })
        }) {

        WarmParticles(phase = particleDrift)


        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(380.dp)
                .scale(glowPulse * 0.9f)
                .blur(110.dp)
                .background(
                    Brush.radialGradient(
                        listOf(OrangeLight.copy(alpha = 0.65f), Color.Transparent)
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

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 48.dp, start = 16.dp, end = 16.dp, bottom = 8.dp)
            ) {
                WarmBackButton(
                    modifier = Modifier.align(Alignment.CenterStart),
                    onClick = onBack,
                    ringRot = outerRot
                )

                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .graphicsLayer { alpha = headerAlpha; translationY = headerOffset },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "RESERVATION",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 4.sp,
                        color = TextPrimary
                    )
                    Text(
                        text = "DETAILS",
                        fontSize = 9.sp,
                        letterSpacing = 3.sp,
                        fontWeight = FontWeight.Medium,
                        color = PrimaryGreen.copy(alpha = 0.7f)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp)
                    .padding(top = 16.dp, bottom = 24.dp)
            ) {

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .size(120.dp)
                        .graphicsLayer { alpha = headerAlpha }
                ) {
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
                            val a = if (i % 3 == 0) 0.38f else 0.10f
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
                        .size(86.dp)
                        .rotate(innerRot)) {
                        drawCircle(
                            color = OrangeDim.copy(alpha = 0.18f),
                            radius = size.minDimension / 2f,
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
                                        OrangeLight.copy(alpha = 0.4f)
                                    )
                                )
                            )
                            .border(
                                1.5.dp,
                                Brush.sweepGradient(
                                    listOf(
                                        PrimaryGreen.copy(alpha = 0.9f),
                                        OrangeDim.copy(alpha = 0.4f),
                                        LightGreen.copy(alpha = 0.7f),
                                        PrimaryGreen.copy(alpha = 0.9f)
                                    )
                                ),
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = PrimaryGreen,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                Spacer(Modifier.height(24.dp))

                val subAlpha by animateFloatAsState(
                    targetValue = if (startAnimation) 1f else 0f,
                    animationSpec = tween(600, delayMillis = 200), label = "sa"
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(OrangeLight.copy(alpha = 0.45f))
                        .border(1.dp, PrimaryGreen.copy(alpha = 0.12f), RoundedCornerShape(14.dp))
                        .padding(14.dp)
                        .graphicsLayer { alpha = subAlpha }
                ) {
                    Text(
                        text = "Enter your details to reserve this item. It will be added to your cart for final confirmation.",
                        fontSize = 13.sp,
                        color = TextSecondary,
                        lineHeight = 20.sp
                    )
                }

                Spacer(Modifier.height(28.dp))

                WarmSectionLabel(
                    title = "YOUR INFORMATION",
                    isVisible = startAnimation,
                    delay = 250
                )

                Spacer(Modifier.height(12.dp))

                WarmTextField(
                    value = name,
                    onValueChange = viewModel::updateName,
                    label = "Full Name",
                    icon = Icons.Default.Person,
                    index = 0,
                    isVisible = startAnimation
                )

                Spacer(Modifier.height(12.dp))

                WarmTextField(
                    value = phone,
                    onValueChange = viewModel::updatePhone,
                    label = "Phone Number",
                    icon = Icons.Default.Phone,
                    keyboardType = KeyboardType.Phone,
                    index = 1,
                    isVisible = startAnimation
                )

                Spacer(Modifier.height(32.dp))

                val divW by animateDpAsState(
                    targetValue = if (startAnimation) 60.dp else 0.dp,
                    animationSpec = tween(600, delayMillis = 400, easing = FastOutSlowInEasing),
                    label = "dw"
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .width(divW)
                        .height(2.dp)
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    Color.Transparent,
                                    PrimaryGreen.copy(alpha = 0.6f),
                                    Color.Transparent
                                )
                            )
                        )
                )

                Spacer(Modifier.height(16.dp))

                WarmSubmitButton(
                    label = "ADD TO CART",
                    enabled = isFormValid,
                    shimmer = shimmerBtn,
                    glowPulse = glowPulse,
                    onClick = {
                        if (isFormValid) viewModel.submitOrderToCart(onSuccess = onAddedToCart)
                    }
                )

                Spacer(Modifier.height(16.dp))
                WarmTagStrip(modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun WarmTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text,
    index: Int,
    isVisible: Boolean
) {
    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(500, delayMillis = 300 + index * 100), label = "tfa$index"
    )
    val offsetY by animateFloatAsState(
        targetValue = if (isVisible) 0f else 20f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow),
        label = "tfo$index"
    )

    val isFocused = remember { mutableStateOf(false) }
    val borderColor by animateColorAsState(
        targetValue = if (isFocused.value) PrimaryGreen else PrimaryGreen.copy(alpha = 0.18f),
        animationSpec = tween(200), label = "tfbc$index"
    )
    val bgColor by animateColorAsState(
        targetValue = if (isFocused.value) DarkSurface else DarkSurface.copy(alpha = 0.7f),
        animationSpec = tween(200), label = "tfbg$index"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer { this.alpha = alpha; translationY = offsetY }
            .clip(RoundedCornerShape(14.dp))
            .background(bgColor)
            .border(1.dp, borderColor, RoundedCornerShape(14.dp))
    ) {
        if (isFocused.value) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.5.dp)
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                PrimaryGreen.copy(alpha = 0.6f),
                                OrangeDim.copy(alpha = 0.3f),
                                Color.Transparent
                            )
                        )
                    )
            )
        }

        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(PrimaryGreen.copy(alpha = if (isFocused.value) 0.12f else 0.06f))
                    .border(
                        1.dp,
                        PrimaryGreen.copy(alpha = if (isFocused.value) 0.30f else 0.12f),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (isFocused.value) PrimaryGreen else PrimaryGreen.copy(alpha = 0.5f),
                    modifier = Modifier.size(18.dp)
                )
            }

            Spacer(Modifier.width(10.dp))

            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
                textStyle = androidx.compose.ui.text.TextStyle(
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary
                ),
                decorationBox = { inner ->
                    Column {
                        Text(
                            text = label.uppercase(),
                            fontSize = 7.sp,
                            letterSpacing = 1.5.sp,
                            color = if (isFocused.value) PrimaryGreen.copy(alpha = 0.8f) else TextSecondary.copy(
                                alpha = 0.5f
                            ),
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(Modifier.height(2.dp))
                        inner()
                        Spacer(Modifier.height(8.dp))
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .onFocusChanged { isFocused.value = it.isFocused }
            )
        }
    }
}

@Composable
private fun WarmSubmitButton(
    label: String,
    enabled: Boolean,
    shimmer: Float,
    glowPulse: Float,
    onClick: () -> Unit
) {
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.96f else 1f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy), label = "wsbs"
    )
    val btnAlpha by animateFloatAsState(
        targetValue = if (enabled) 1f else 0.45f,
        animationSpec = tween(250), label = "wsba"
    )

    Box(
        modifier = Modifier.fillMaxWidth()
    ) {
        if (enabled) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .scale(glowPulse * 0.85f)
                    .blur(16.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(PrimaryGreen.copy(alpha = 0.22f))
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .scale(scale)
                .graphicsLayer { alpha = btnAlpha }
                .clip(RoundedCornerShape(16.dp))
                .background(
                    if (enabled)
                        Brush.horizontalGradient(listOf(PrimaryGreen, OrangeDim))
                    else
                        Brush.horizontalGradient(listOf(DarkSurface, DarkSurface))
                )
                .then(
                    if (!enabled)
                        Modifier.border(
                            1.dp,
                            PrimaryGreen.copy(alpha = 0.18f),
                            RoundedCornerShape(16.dp)
                        )
                    else Modifier
                )
                .pointerInput(Unit) {
                    detectTapGestures(
                        onPress = {
                            if (enabled) {
                                pressed = true; tryAwaitRelease(); pressed = false; onClick()
                            }
                        }
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            if (enabled) {
                val st = shimmer.coerceIn(0f, 1f)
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
            }
            Text(
                text = label,
                fontSize = 14.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 3.sp,
                color = if (enabled) Color.White else TextSecondary.copy(alpha = 0.4f)
            )
        }
    }
}