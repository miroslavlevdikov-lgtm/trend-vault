package com.app.mshekari.ui.screens.catalog

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.app.mshekari.data.repository.Product
import com.app.mshekari.ui.theme.DarkBackground
import com.app.mshekari.ui.theme.DarkSurface
import com.app.mshekari.ui.theme.PrimaryGreen
import com.app.mshekari.ui.theme.TextSecondary
import org.koin.androidx.compose.koinViewModel
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.mshekari.ui.screens.splash.WarmParticles
import com.app.mshekari.ui.theme.OrangeDim
import com.app.mshekari.ui.theme.OrangeLight
import com.app.mshekari.ui.theme.TextPrimary
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel

@Composable
fun CatalogScreen(
    viewModel: TRVTCatalogViewModel = koinViewModel(),
    onNavigateToProduct: (Int) -> Unit
) {
    val categories by viewModel.categories.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val products by viewModel.products.collectAsState()
    var startAnimation by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { delay(80); startAnimation = true }

    val inf = rememberInfiniteTransition(label = "cat_ambient")
    val particleDrift by inf.animateFloat(
        0f, 1f, infiniteRepeatable(tween(11000, easing = LinearEasing)), label = "drift"
    )
    val glowPulse by inf.animateFloat(
        0.6f, 1f,
        infiniteRepeatable(tween(2600, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "gp"
    )

    val headerAlpha by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(700, easing = FastOutSlowInEasing), label = "ha"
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

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
                .scale(glowPulse * 0.9f)
                .blur(110.dp)
                .background(
                    Brush.radialGradient(
                        listOf(OrangeLight.copy(alpha = 0.65f), Color.Transparent)
                    )
                )
        )

        WarmParticles(phase = particleDrift)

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
                Text(
                    text = "COLLECTION",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 5.sp,
                    color = TextPrimary
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "SHOP THE SELECTION",
                    fontSize = 10.sp,
                    letterSpacing = 3.sp,
                    fontWeight = FontWeight.Medium,
                    color = PrimaryGreen.copy(alpha = 0.7f)
                )
                Spacer(Modifier.height(8.dp))
                val divW by animateDpAsState(
                    targetValue = if (startAnimation) 72.dp else 0.dp,
                    animationSpec = tween(700, delayMillis = 160, easing = FastOutSlowInEasing),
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
            }

            Spacer(Modifier.height(16.dp))

            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                itemsIndexed(categories) { index, category ->
                    WarmCategoryChip(
                        category = category,
                        isSelected = category == selectedCategory,
                        index = index,
                        isVisible = startAnimation,
                        onClick = { viewModel.selectCategory(category) }
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                itemsIndexed(products, key = { _, p -> p.id }) { index, product ->
                    VaultProductCard(
                        product = product,
                        index = index,
                        isVisible = startAnimation,
                        onClick = { onNavigateToProduct(product.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun WarmCategoryChip(
    category: String,
    isSelected: Boolean,
    index: Int,
    isVisible: Boolean,
    onClick: () -> Unit
) {
    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(500, delayMillis = 200 + index * 50),
        label = "cca$index"
    )
    val bgColor by animateColorAsState(
        targetValue = if (isSelected) PrimaryGreen else DarkSurface,
        animationSpec = tween(220), label = "ccbg"
    )
    val borderColor by animateColorAsState(
        targetValue = if (isSelected) PrimaryGreen else PrimaryGreen.copy(alpha = 0.18f),
        animationSpec = tween(220), label = "ccb"
    )
    val textColor by animateColorAsState(
        targetValue = if (isSelected) DarkBackground else TextSecondary,
        animationSpec = tween(220), label = "cct"
    )
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1.04f else 1f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy), label = "ccs"
    )

    Box(
        modifier = Modifier
            .graphicsLayer { this.alpha = alpha; scaleX = scale; scaleY = scale }
            .clip(RoundedCornerShape(50))
            .background(bgColor)
            .border(1.dp, borderColor, RoundedCornerShape(50))
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { onClick() }
            .padding(horizontal = 18.dp, vertical = 9.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = category.uppercase(),
            fontSize = 9.sp,
            letterSpacing = 2.sp,
            fontWeight = FontWeight.Black,
            color = textColor
        )
    }
}

@Composable
fun VaultProductCard(
    product: Product,
    index: Int,
    isVisible: Boolean,
    onClick: () -> Unit
) {
    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(500, delayMillis = 160 + index * 45),
        label = "vpa$index"
    )
    val offsetY by animateFloatAsState(
        targetValue = if (isVisible) 0f else 18f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow),
        label = "vpo$index"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer { this.alpha = alpha; translationY = offsetY }
            .clip(RoundedCornerShape(16.dp))
            .background(DarkSurface)
            .border(1.dp, PrimaryGreen.copy(alpha = 0.08f), RoundedCornerShape(16.dp))
            .clickable { onClick() }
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
                    .size(90.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .border(1.dp, PrimaryGreen.copy(alpha = 0.12f), RoundedCornerShape(12.dp))
            ) {
                AsyncImage(
                    model = product.imageUrl,
                    contentDescription = product.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, OrangeLight.copy(alpha = 0.18f))
                            )
                        )
                )
            }

            Spacer(Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = product.name,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(PrimaryGreen.copy(alpha = 0.09f))
                        .padding(horizontal = 7.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = product.category.uppercase(),
                        fontSize = 7.sp,
                        letterSpacing = 1.sp,
                        fontWeight = FontWeight.Medium,
                        color = PrimaryGreen.copy(alpha = 0.8f)
                    )
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "$${product.price}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.3.sp,
                    color = PrimaryGreen
                )
            }

            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(PrimaryGreen.copy(alpha = 0.10f))
                    .border(1.dp, PrimaryGreen.copy(alpha = 0.22f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.ChevronRight,
                    contentDescription = null,
                    tint = PrimaryGreen,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
fun WarmSectionLabel(title: String, isVisible: Boolean, delay: Int = 0) {
    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(500, delayMillis = delay),
        label = "wsl_$title"
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer { this.alpha = alpha },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .width(3.dp)
                .height(16.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(PrimaryGreen)
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = title,
            fontSize = 10.sp,
            letterSpacing = 2.5.sp,
            fontWeight = FontWeight.ExtraBold,
            color = TextSecondary.copy(alpha = 0.75f)
        )
    }
}
