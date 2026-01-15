package com.habiba.ui.homeScreenViewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.habiba.domain.model.CartData
import com.habiba.domain.model.PlantItem
import com.habiba.domain.model.Shop
import com.habiba.domain.model.ShopPlant
import com.habiba.domain.model.UserData
import com.habiba.domain.useCases.iHomeUseCases.IGetAllPlantsUseCase
import com.habiba.domain.useCases.iHomeUseCases.IGetPlantByNameUseCase
import com.habiba.domain.useCases.iHomeUseCases.IGetPlantsByCategoryUseCase
import com.habiba.domain.useCases.iHomeUseCases.IGetPlantsByNearestShop
import com.habiba.domain.useCases.iHomeUseCases.IGetRandomPlantUseCase
import com.habiba.domain.useCases.iHomeUseCases.IRefreshItemsUseCase
import com.habiba.domain.usecaseInterface.IAddNewCartItem
import com.habiba.domain.usecaseInterface.IAddNewUser
import com.habiba.domain.usecaseInterface.IGetCartItems
import com.habiba.domain.usecaseInterface.IGetUser
import com.habiba.domain.usecasesInterface.GetUserSharedPreferenceInterface
import com.habiba.ui.shopsList.SharedShopsState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeScreenViewModel @Inject constructor(
    private val getAllPlantsUseCase: IGetAllPlantsUseCase,
    private val getPlantsByCategoryUseCase: IGetPlantsByCategoryUseCase,
    private val getPlantsByNearestShopUseCase: IGetPlantsByNearestShop,
    private val getPlantByNameUseCase: IGetPlantByNameUseCase,
    private val getPlantByRandomUseCase: IGetRandomPlantUseCase,
    private val addPlantToCartUseCase: IAddNewCartItem,
    private val getUserById: IGetUser,
    private val getCartItemsUseCase: IGetCartItems,
    private val getUserSession : GetUserSharedPreferenceInterface

) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state.asStateFlow()

    //for shops list / details view model
    val shops = SharedShopsState.shops


    var user :UserData? =UserData(
        userId = "",
        email = "",
        password = "",
        userName = "",
        loginBefore = true,
        userImage = null

    )
    var plants :List<CartData> = emptyList()

    init {
        Log.d("HabibaLog", " View model init")
        onEvent(HomeEvents.Load)

    }

    fun onEvent(event: HomeEvents) {
        when (event) {
            is HomeEvents.CategoryPressed -> onCategoryPressed(event.categoryPressed)
            is HomeEvents.Load -> onHomeScreenLoading()
            is HomeEvents.LocationPermissionGranted -> onLocationPermissionGranted(event.Lat, event.Lng)
            is HomeEvents.SearchPressed -> onSearchPressed(event.plantName)
            is HomeEvents.AddToCart -> onAddToCart(event.plantItem)
            is HomeEvents.CategoricalPlantPressed -> {
                val shops = allShopsForPlant(
                    _state.value.rawItems,
                    event.plantItem.plant.generalPlantId
                )
                SharedShopsState.setShops(shops)
            }
        }
    }

    private fun allShopsForPlant(allItems: List<PlantItem>, plantGeneralId: String):List<ShopPlant>{

        return allItems.filter { it.plant.generalPlantId == plantGeneralId }.map {
            ShopPlant(
               shop = it.shop,
                plant = it.plant,
                potOption = it.potOptions,
                plantPrice = it.price,
                distanceInKm = it.distanceKm,

            )
        }.distinct()

    }
    private fun onAddToCart(plantItem: PlantItem) {
        viewModelScope.launch {
            val newCartItem = CartData(
                userId = getUserSession(),
                plantId = plantItem.plant.id,
                plantName = plantItem.plant.name,
                plantImage = plantItem.plant.image,
                unitPrice = plantItem.price.value,
                quantity = 1,
            )

            // Insert into DB
            addPlantToCartUseCase(newCartItem)

            // Update UI state immediately
            val updatedItems = _state.value.nearestItems.map {
                if (it.plant.id == plantItem.plant.id) {
                    // change its UI (for example: mark as inCart = true)
                    it.copy(isInCart = true)
                } else it
            }

            _state.value = _state.value.copy(
                nearestItems = updatedItems
            )
        }
    }

    private fun getNearestShop(rawList: List<PlantItem>, userLat: Double?, userLng: Double?) {
        viewModelScope.launch {
            val nearestShops = getPlantsByNearestShopUseCase(rawList, userLat, userLng)
            val cartItems = getCartItemsUseCase(getUserSession())

            nearestShops.map { plantItem ->
                val cartItem = cartItems.find { it.plantId == plantItem.plant.id }
                if (cartItem != null) {
                    plantItem.isInCart = true
                    plantItem.quantityInTheCart = cartItem.quantity
                } else {
                    plantItem.isInCart = false
                }
            }

            _state.value = _state.value.copy(
                nearestItems = nearestShops
            )
        }
    }

    private fun onHomeScreenLoading() {
        viewModelScope.launch {

            user = getUserById(getUserSession())
            plants = getCartItemsUseCase(getUserSession())

            Log.d("habibaviewmodelLog", "User ID: ${user?.userId} , name : ${user?.userName} , plants items he has : ${plants.size}")

            getAllPlantsUseCase().collect { list ->
                _state.update { s ->
                    Log.d("HabibaLog", " View model collect : ${list.size}")
                    s.copy(
                        rawItems = list,
                        categoricalItems = getPlantsByCategoryUseCase(list, s.selectedCategoryId),
                        randomItem =getPlantByRandomUseCase(list) ,
                        categoryList = list.map { it.plant.category.name }.distinct(),
                        isLoading = false,
                        error = null,
                        userData = user,
                    )
                }
                getNearestShop(
                    _state.value.rawItems,
                    _state.value.userLat,
                    _state.value.userLng
                )

            }
        }
    }

    private fun onSearchPressed(plantName: String) {
        _state.update { s ->
            s.copy(
                query = plantName,
                isSearching = false,
                searchItems = getPlantByNameUseCase(s.rawItems, plantName)
            )
        }
    }

    private fun onLocationPermissionGranted(lat: Double?, lng: Double?) {
        _state.update { s ->
            s.copy(
                userLat = lat,
                userLng = lng,
                nearestItems = getPlantsByNearestShopUseCase(s.rawItems, lat, lng)
            )
        }
    }

    private fun onCategoryPressed(categoryPressed: String?) {
        _state.update { s ->
            s.copy(
                selectedCategoryId = categoryPressed,
                categoricalItems = getPlantsByCategoryUseCase(s.rawItems, categoryPressed)
            )
        }
        Log.d("HabibaLog", " View model category pressed : ${_state.value.selectedCategoryId} , list : ${_state.value.categoricalItems} , categoryId : ${_state.value.selectedCategoryId}")

    }

}
