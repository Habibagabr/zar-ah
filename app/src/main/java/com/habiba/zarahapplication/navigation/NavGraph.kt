package com.habiba.zarahapplication.navigation

import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.habiba.ui.cameraScreenUi.CameraScreen
import com.habiba.core.ui.Camera
import com.habiba.core.ui.Cart
import com.habiba.core.ui.Details
import com.habiba.core.ui.DetailsCategory
import com.habiba.core.ui.ForgotPassword
import com.habiba.core.ui.Home
import com.habiba.core.ui.LogIn
import com.habiba.core.ui.Profile
import com.habiba.core.ui.SearchScreen
import com.habiba.core.ui.SignUp
import com.habiba.core.ui.SplashScreen
import com.habiba.core.ui.Watering
import com.habiba.core.ui.WelcomeScreen
import com.habiba.core.ui.theme.Beige
import com.habiba.feature.splash.ui.splashScreenUi.SplashScreenUi
import com.habiba.feature.splash.ui.splashScreenViewModel.SplashScreenViewModel
import com.habiba.ui.detailsScreenUi.DetailsScreen
import com.habiba.ui.HomeScreensUi.HomeScreenUi
import com.habiba.ui.cameraViewModel.CameraViewModel
import com.habiba.ui.caringScreenUi.WateringScreenUi
import com.habiba.ui.cartScreenUi.CartScreenUi
import com.habiba.ui.cartScreenViewModel.CartViewModel
import com.habiba.ui.detailsViewModel.DetailViewModel
import com.habiba.ui.homeScreenViewModel.HomeEvents
import com.habiba.ui.homeScreenViewModel.HomeScreenViewModel
import com.habiba.ui.loginScreen.LoginScreenUi
import com.habiba.ui.loginScreen.LoginViewModel
import com.habiba.ui.searchScreenUi.SearchScreenUi
import com.habiba.ui.signupScreen.signupViewModel.SignupViewModel
import com.habiba.ui.signupScreen.ui.SignUpScreenUi
import com.habiba.ui.userProfile.UserProfileScreenUi
import com.habiba.ui.userProfile.UserProfileViewModel
import com.habiba.ui.wateringScreenViewModel.CaringViewModel
import com.habiba.ui.welcomeScreen.WelcomeScreen

@RequiresApi(Build.VERSION_CODES.P)
@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = SplashScreen
    ) {

            composable<SplashScreen> {
                val splashScreenViewModel : SplashScreenViewModel = hiltViewModel()
                val splashScreenState by splashScreenViewModel.state.collectAsStateWithLifecycle()
                SplashScreenUi(
                    navController = navController,
                    state = splashScreenState,
                    onEvent = splashScreenViewModel::onEvent
                )
            }

        composable<WelcomeScreen> {
            WelcomeScreen(navController = navController)
        }

        composable<SignUp> {
            val SignUpViewModel: SignupViewModel = hiltViewModel()
            val signupState by SignUpViewModel.state.collectAsStateWithLifecycle()
            SignUpScreenUi(
                navController = navController,
                state = signupState,
                onEvent = SignUpViewModel::onEvent
            )

        }

        composable<LogIn>{
            val loginViewModel: LoginViewModel = hiltViewModel()
            val loginState by loginViewModel.state.collectAsStateWithLifecycle()
            LoginScreenUi(
                navController = navController,
                state = loginState,
                onEvent = loginViewModel::onEvents
            )
        }

        composable<ForgotPassword>{

        }

        composable<Profile> {
            val userProfileViewModel: UserProfileViewModel = hiltViewModel()
            val userProfileState by userProfileViewModel.state.collectAsStateWithLifecycle()
            UserProfileScreenUi(
                navController = navController,
                state = userProfileState,
                onEvent = userProfileViewModel::onEvent

            )

        }

        composable<Watering> {
            val wateringViewModel: CaringViewModel = hiltViewModel()
            val wateringState by wateringViewModel.state.collectAsStateWithLifecycle()
            WateringScreenUi(
                state = wateringState,
                onEvent = wateringViewModel::onEvent
            )
        }

        composable<Home> {
            val homeViewModel: HomeScreenViewModel = hiltViewModel()
            val homeState by homeViewModel.state.collectAsStateWithLifecycle()

            val context = LocalContext.current
            val lifecycleOwner = LocalLifecycleOwner.current

            val permissionLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.RequestPermission()
            ) { isGranted ->
                if (isGranted) {
                    getUserLocation(context) { lat, lon ->
                        homeViewModel.onEvent(
                            HomeEvents.LocationPermissionGranted(lat, lon)
                        )
                    }
                } else {
                    homeViewModel.onEvent(
                        HomeEvents.LocationPermissionGranted(null, null)
                    )
                }
            }
            LaunchedEffect(Unit) {
                permissionLauncher.launch(android.Manifest.permission.ACCESS_COARSE_LOCATION)
            }

             HomeScreenUi(
                        state = homeState,
                        onEvent = homeViewModel::onEvent,
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Beige),
                        navController = navController
                    )



        }
        composable<Details> { backStackEntry ->
            val arguments = backStackEntry.toRoute<Details>()
            val plantId = arguments.plantId

            val detailsViewModel: DetailViewModel = hiltViewModel()
            val detailState by detailsViewModel.detailState.collectAsStateWithLifecycle()
                    DetailsScreen(
                        state = detailState,
                        navController = navController,
                        onEvent = detailsViewModel::onEvent,
                        fromNearestShop = true
                    )

        }

        composable<SearchScreen> {
            SearchScreenUi(
                navController = navController
            )

        }
        composable<DetailsCategory>{backStackEntry->
            val arguments = backStackEntry.toRoute<Details>()
            val plantId = arguments.plantId

            val detailsViewModel: DetailViewModel = hiltViewModel()
            val detailState by detailsViewModel.detailState.collectAsStateWithLifecycle()
            DetailsScreen(
                state = detailState,
                navController = navController,
                onEvent = detailsViewModel::onEvent,
                fromNearestShop = false
            )




        }

        composable<Camera> {
            val cameraViewModel: CameraViewModel = hiltViewModel()
            val cameraState by cameraViewModel.state.collectAsStateWithLifecycle()
             Box(
                 modifier = Modifier
                        .fillMaxSize()
//                        .background(Color.Black)
                ) {
                    CameraScreen(
                        state = cameraState,
                        navController = navController
                    )
                }
            }


        composable<Cart> {
            val cartViewModel: CartViewModel = hiltViewModel()
            val cartState by cartViewModel.state.collectAsStateWithLifecycle()
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Beige)
                ) {
                    CartScreenUi(
                        state = cartState,
                        navController = navController,
                        onEvent = cartViewModel::onEvent
                    )
                }

            }

        }
    }

