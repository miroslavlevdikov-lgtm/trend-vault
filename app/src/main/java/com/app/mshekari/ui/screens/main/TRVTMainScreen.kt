package com.app.mshekari.ui.screens.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.app.mshekari.navigation.ArticleDetails
import com.app.mshekari.navigation.Cart
import com.app.mshekari.navigation.Catalog
import com.app.mshekari.navigation.Home
import com.app.mshekari.navigation.OrderForm
import com.app.mshekari.navigation.Orders
import com.app.mshekari.navigation.TRVT
import com.app.mshekari.navigation.Settings
import com.app.mshekari.ui.components.BottomNavigationBar
import com.app.mshekari.ui.screens.cart.CartScreen
import com.app.mshekari.ui.screens.catalog.CatalogScreen
import com.app.mshekari.ui.screens.catalog.TRVTScreen
import com.app.mshekari.ui.screens.home.ArticleDetailsScreen
import com.app.mshekari.ui.screens.home.HomeScreen
import com.app.mshekari.ui.screens.order.OrderFormScreen
import com.app.mshekari.ui.screens.orders.OrdersScreen
import com.app.mshekari.ui.screens.settings.SettingsScreen
import com.app.mshekari.ui.theme.DarkBackground

@Composable
fun MainScreen(navController: NavHostController = rememberNavController()) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                currentDestination = currentDestination,
                onNavigate = { route ->
                    navController.navigate(route) {
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        },
        containerColor = DarkBackground
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            NavHost(navController = navController, startDestination = Home) {
                composable<Home> {
                    HomeScreen(
                        onArticleClick = { articleId ->
                            navController.navigate(
                                ArticleDetails(articleId)
                            )
                        }
                    )
                }
                composable<ArticleDetails> { backStackEntry ->
                    val details: ArticleDetails =
                        backStackEntry.toRoute()
                    ArticleDetailsScreen(
                        articleId = details.articleId,
                        onBackClick = { navController.popBackStack() }
                    )
                }
                composable<Catalog> {
                    CatalogScreen(
                        onNavigateToProduct = { productId ->
                            navController.navigate(
                                TRVT(productId)
                            )
                        }
                    )
                }
                composable<Orders> { OrdersScreen() }
                composable<Settings> { SettingsScreen() }
                composable<TRVT> {
                    TRVTScreen(
                        onBack = { navController.popBackStack() },
                        onAddToOrder = { productId ->
                            navController.navigate(
                                OrderForm(productId)
                            )
                        }
                    )
                }
                composable<OrderForm> {
                    OrderFormScreen(
                        onBack = { navController.popBackStack() },
                        onAddedToCart = {
                            navController.popBackStack(
                                Catalog,
                                inclusive = false
                            )
                            navController.navigate(Cart) {
                                launchSingleTop = true
                            }
                        }
                    )
                }
                composable<Cart> {
                    CartScreen(
                        onNavigateHome = {
                            navController.navigate(Home) {
                                popUpTo(navController.graph.startDestinationId) {
                                    inclusive = false
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}
