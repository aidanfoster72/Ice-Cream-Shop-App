package com.example.icecreamshop

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import kotlinx.coroutines.launch
import kotlin.math.min

@Composable
fun OrderScreen(iceCreamViewModel: IceCreamViewModel, navController: NavHostController) {
    var allIceCreamOrders by remember { mutableStateOf(emptyList<IceCreamOrder>()) }
    val coroutineScope = rememberCoroutineScope()
    var sortByPrice by remember { mutableStateOf(false) }
    var sortByQuantity by remember { mutableStateOf(false) }

    val configuration = LocalConfiguration.current
    val portraitScreenWidth = min(configuration.screenWidthDp, configuration.screenHeightDp).dp

    val dynamicPadding = if (portraitScreenWidth < 600.dp) 10.dp else 20.dp
    val dynamicSizeHeight = if (portraitScreenWidth < 600.dp) 40.dp else 80.dp
    val dynamicSizeWidth = if (portraitScreenWidth < 600.dp) 125.dp else 250.dp
    val dynamicSizeIcon = if (portraitScreenWidth < 600.dp) 40.dp else 80.dp
    val dynamicFontSize = if (portraitScreenWidth < 600.dp) 16.sp else 24.sp


    LaunchedEffect(sortByPrice,sortByQuantity) {
        if (sortByPrice) {
            iceCreamViewModel.getOrdersSortedByPrice().collect { orders ->
                allIceCreamOrders = orders
            }
        }
        if (sortByQuantity) {
            iceCreamViewModel.getOrdersSortedByQuantity().collect { orders ->
                allIceCreamOrders = orders
            }
        }
        else {
            iceCreamViewModel.getAllOrders().collect { orders ->
                allIceCreamOrders = orders
            }
        }
    }
    Column(
        modifier = Modifier.padding(dynamicPadding)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ){
            Button(
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(20, 142, 204)
                ),
                onClick = {
                    navController.navigate(IceCreamShopScreen.IceCreamLayout.name) {
                        launchSingleTop = true
                    } },
                modifier = Modifier
                    .padding(dynamicPadding)
                    .size(dynamicSizeIcon * 2, dynamicSizeIcon),
            ) {
                Icon(
                    imageVector = Icons.Filled.Home,
                    contentDescription = null,
                    modifier = Modifier.size(dynamicSizeIcon)
                    )
                }

            Button(
                onClick = {
                    navController.navigate(IceCreamShopScreen.CartScreen.name) {
                        launchSingleTop = true
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(20, 142, 204)
                ),
                modifier = Modifier
                    .padding(dynamicPadding)
                    .size(dynamicSizeIcon * 2, dynamicSizeIcon),
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.shoppingcart),
                    contentDescription = null,
                    modifier = Modifier.size(dynamicSizeIcon)
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ){
            Button(
                onClick = { sortByQuantity = !sortByQuantity },
                modifier = Modifier
                    .size(dynamicSizeWidth, dynamicSizeHeight),
                colors = ButtonDefaults.buttonColors(containerColor = Color(20, 142, 204))
            ) {
                Text(if (sortByQuantity) "Default" else "Quantity",
                    fontSize = dynamicFontSize)
            }

            Button(
                onClick = { sortByPrice = !sortByPrice },
                modifier = Modifier
                    .size(dynamicSizeWidth, dynamicSizeHeight),
                colors = ButtonDefaults.buttonColors(containerColor = Color(20, 142, 204))
            ) {
                Text(if (sortByPrice) "Default" else "Price",
                    fontSize = dynamicFontSize)
            }
        }

        Text("ORDERS",
            modifier = Modifier.padding(dynamicPadding),
            fontSize = dynamicFontSize*2,
        )
        LazyColumn {
            items(allIceCreamOrders) { order ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                ) {
                    Text(
                        "Flavour: ${order.flavour}, Quantity: ${order.quantity}, Type: ${order.type}, Total Cost: ${order.totalCost}",
                        modifier = Modifier.weight(1f),
                        fontSize = dynamicFontSize,

                    )
                    Button(
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(20, 142, 204)
                        ),
                        onClick = {
                            coroutineScope.launch {
                                iceCreamViewModel.deleteOrder(order)
                                allIceCreamOrders = allIceCreamOrders - order
                            }
                        }
                    ) {
                        Text("X",
                            fontSize = dynamicFontSize)
                    }
                }
            }
        }
    }
}