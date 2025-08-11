package com.example.icecreamshop

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

enum class IceCreamShopScreen {
    IceCreamLayout,
    CartScreen,
    OrderScreen
}

@Composable
fun IceCreamApp(iceCreamViewModel: IceCreamViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = IceCreamShopScreen.IceCreamLayout.name
    ) {
        composable(route = IceCreamShopScreen.IceCreamLayout.name) {
            IceCreamLayout(
                iceCreamInfoList = iceCreamInfoList,
                navController = navController,
                onItemAdded = { newItem ->
                    iceCreamViewModel.addItem(newItem)
                },
            )
        }
        composable(route = IceCreamShopScreen.CartScreen.name) {
            CartScreen(
                addedItems = iceCreamViewModel.addedIceCreamItems.toList(),
                onItemRemoved = { removedItem ->
                    iceCreamViewModel.removeItem(removedItem)
                },
                onClearAll = {
                    iceCreamViewModel.clearItems()
                },
                navController = navController,
                iceCreamViewModel = iceCreamViewModel
            )
        }
        composable(route = IceCreamShopScreen.OrderScreen.name) {
            OrderScreen(iceCreamViewModel, navController)
        }
    }
}





