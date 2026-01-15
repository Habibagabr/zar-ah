package com.habiba.zarahapplication.screensTransitions

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.runtime.Composable
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable

inline fun <reified T: Any> NavGraphBuilder.typedComposable(
    noinline content: @Composable AnimatedContentScope.(NavBackStackEntry) -> Unit
) {
    composable<T>(
        enterTransition = DefaultTransitions.enter,
        exitTransition = DefaultTransitions.exit,
        popEnterTransition = DefaultTransitions.popEnter,
        popExitTransition = DefaultTransitions.popExit,
        content =content,
    )
}
