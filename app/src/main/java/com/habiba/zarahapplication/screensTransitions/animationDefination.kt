package com.habiba.zarahapplication.screensTransitions

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.ui.unit.IntOffset
import androidx.navigation.NavBackStackEntry

typealias EnterT = AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition?
typealias ExitT  = AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition?

object DefaultTransitions {
    private val slideSpec: FiniteAnimationSpec<IntOffset> =
        tween(durationMillis = 350, easing = LinearEasing)

    val enter: EnterT = {
        slideIntoContainer(SlideDirection.Left, animationSpec = slideSpec)
    }
    val exit: ExitT = {
        slideOutOfContainer(SlideDirection.Left, animationSpec = slideSpec)
    }

    val popEnter: EnterT = {
        slideIntoContainer(SlideDirection.Right, animationSpec = slideSpec)
    }
    val popExit: ExitT = {
        slideOutOfContainer(SlideDirection.Right, animationSpec = slideSpec)
    }
}
