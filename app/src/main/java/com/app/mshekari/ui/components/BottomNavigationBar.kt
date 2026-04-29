package com.app.mshekari.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.ManageAccounts
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import com.app.mshekari.navigation.Catalog
import com.app.mshekari.navigation.Home
import com.app.mshekari.navigation.Orders
import com.app.mshekari.navigation.Settings
import com.app.mshekari.ui.theme.DarkSurface
import com.app.mshekari.ui.theme.PrimaryGreen
import com.app.mshekari.ui.theme.TextSecondary
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.mshekari.ui.theme.DarkBackground
import com.app.mshekari.ui.theme.OrangeDim
import kotlin.math.cos
import kotlin.math.sin

sealed class BottomNavItem(val route: Any, val icon: ImageVector, val label: String) {
    object HomeNav : BottomNavItem(Home, Icons.Rounded.Home, "Home")
    object CatalogNav : BottomNavItem(Catalog, Icons.Rounded.GridView, "Shop")
    object OrdersNav : BottomNavItem(Orders, Icons.Rounded.ShoppingBag, "Orders")
    object SettingsNav : BottomNavItem(Settings, Icons.Rounded.ManageAccounts, "Profile")
}

@Composable
fun BottomNavigationBar(
    currentDestination: NavDestination?,
    onNavigate: (Any) -> Unit
) {
    val items = listOf(
        BottomNavItem.HomeNav,
        BottomNavItem.CatalogNav,
        BottomNavItem.OrdersNav,
        BottomNavItem.SettingsNav
    )

    val inf = rememberInfiniteTransition(label = "nb_ambient")
    val shimmer by inf.animateFloat(
        -1f, 2f, infiniteRepeatable(tween(3200, easing = LinearEasing)), label = "nb_sh"
    )
    val glowPulse by inf.animateFloat(
        0.6f, 1f,
        infiniteRepeatable(tween(2400, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "nb_gp"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp))
            .background(DarkSurface)
            .border(
                1.dp,
                Brush.verticalGradient(
                    listOf(PrimaryGreen.copy(alpha = 0.22f), Color.Transparent)
                ),
                RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp)
            )
    ) {
        val st = shimmer.coerceIn(0f, 1f)
        Canvas(modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)) {
            val x = st * size.width * 1.4f - size.width * 0.2f
            drawRect(
                brush = Brush.horizontalGradient(
                    listOf(
                        Color.Transparent,
                        PrimaryGreen.copy(alpha = 0.55f),
                        OrangeDim.copy(alpha = 0.3f),
                        Color.Transparent
                    ),
                    startX = x - 90f, endX = x + 90f
                )
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { item ->
                val isSelected = currentDestination?.hierarchy?.any {
                    it.route?.contains(item.route::class.simpleName ?: "") == true
                } == true

                WarmNavItem(
                    item = item,
                    selected = isSelected,
                    glowPulse = glowPulse,
                    onClick = { if (!isSelected) onNavigate(item.route) }
                )
            }
        }
    }
}


@Composable
private fun WarmNavItem(
    item: BottomNavItem,
    selected: Boolean,
    glowPulse: Float,
    onClick: () -> Unit
) {
    var pressed by remember { mutableStateOf(false) }

    val itemScale by animateFloatAsState(
        targetValue = if (pressed) 0.88f else 1f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy), label = "ni_scale"
    )

    val pillWidth by animateDpAsState(
        targetValue = if (selected) 68.dp else 44.dp,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium),
        label = "ni_width"
    )

    val bgColor by animateColorAsState(
        targetValue = if (selected)
            PrimaryGreen
        else
            Color.Transparent,
        animationSpec = tween(220), label = "ni_bg"
    )
    val iconTint by animateColorAsState(
        targetValue = if (selected) DarkBackground else TextSecondary.copy(alpha = 0.5f),
        animationSpec = tween(220), label = "ni_tint"
    )
    val borderAlpha by animateFloatAsState(
        targetValue = if (selected) 0f else 0.14f,
        animationSpec = tween(220), label = "ni_border"
    )
    val labelColor by animateColorAsState(
        targetValue = if (selected) PrimaryGreen else TextSecondary.copy(alpha = 0.35f),
        animationSpec = tween(220), label = "ni_label"
    )

    val inf = rememberInfiniteTransition(label = "ni_rot_${item.label}")
    val ringRot by inf.animateFloat(
        0f, 360f,
        infiniteRepeatable(tween(9000, easing = LinearEasing)),
        label = "ni_ring"
    )
    val shimmerPill by inf.animateFloat(
        -1f, 2f,
        infiniteRepeatable(tween(2400, easing = LinearEasing)),
        label = "ni_sh"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .scale(itemScale)
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = { pressed = true; tryAwaitRelease(); pressed = false; onClick() }
                )
            }
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(48.dp)
        ) {
            if (selected) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .scale(glowPulse * 0.88f)
                        .blur(12.dp)
                        .background(
                            Brush.radialGradient(
                                listOf(PrimaryGreen.copy(alpha = 0.35f), Color.Transparent)
                            ),
                            CircleShape
                        )
                )
            }

            if (selected) {
                Canvas(modifier = Modifier
                    .size(48.dp)
                    .rotate(ringRot)) {
                    val r = size.minDimension / 2f - 1.dp.toPx()
                    for (i in 0 until 12) {
                        val angle = Math.toRadians(i * 30.0).toFloat()
                        drawCircle(
                            color = PrimaryGreen.copy(alpha = if (i % 3 == 0) 0.40f else 0.10f),
                            radius = if (i % 3 == 0) 1.8.dp.toPx() else 0.9.dp.toPx(),
                            center = Offset(center.x + r * cos(angle), center.y + r * sin(angle))
                        )
                    }
                }
            }

            Box(
                modifier = Modifier
                    .width(pillWidth)
                    .height(36.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(bgColor)
                    .border(
                        1.dp,
                        Brush.horizontalGradient(
                            listOf(
                                PrimaryGreen.copy(alpha = borderAlpha),
                                OrangeDim.copy(alpha = borderAlpha * 0.6f),
                                PrimaryGreen.copy(alpha = borderAlpha)
                            )
                        ),
                        RoundedCornerShape(18.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (selected) {
                    val st = shimmerPill.coerceIn(0f, 1f)
                    Canvas(modifier = Modifier.matchParentSize()) {
                        val x = st * size.width * 1.4f - size.width * 0.2f
                        drawRect(
                            brush = Brush.horizontalGradient(
                                listOf(
                                    Color.Transparent,
                                    Color.White.copy(alpha = 0.18f),
                                    Color.Transparent
                                ),
                                startX = x - 30f, endX = x + 30f
                            )
                        )
                    }
                }

                Icon(
                    imageVector = item.icon,
                    contentDescription = item.label,
                    tint = iconTint,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        Spacer(Modifier.height(2.dp))

        Text(
            text = item.label.uppercase(),
            fontSize = 7.sp,
            letterSpacing = 1.sp,
            fontWeight = if (selected) FontWeight.Black else FontWeight.Normal,
            color = labelColor
        )
    }
}
