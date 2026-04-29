package com.app.mshekari.navigation

import kotlinx.serialization.Serializable

@Serializable object Splash

@Serializable object Onboarding

@Serializable object Main

@Serializable object Home

@Serializable object Catalog

@Serializable object Orders

@Serializable object Settings

@Serializable data class TRVT(val productId: Int)

@Serializable data class OrderForm(val productId: Int)

@Serializable object Cart

@Serializable data class ArticleDetails(val articleId: Int)
