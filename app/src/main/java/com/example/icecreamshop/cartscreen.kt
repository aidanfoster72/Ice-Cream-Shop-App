package com.example.icecreamshop

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.NumberFormat
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavHostController
import kotlinx.coroutines.launch
import kotlin.math.min

@Composable
fun CartScreen(
    addedItems: List<IceCreamItemData>,
    onItemRemoved: (IceCreamItemData) -> Unit,
    onClearAll: () -> Unit,
    navController: NavHostController,
    iceCreamViewModel: IceCreamViewModel
) {
    val configuration = LocalConfiguration.current
    val scope = rememberCoroutineScope()
    val portraitScreenWidth = min(configuration.screenWidthDp, configuration.screenHeightDp).dp

    val dynamicPadding = if (portraitScreenWidth < 600.dp ) 10.dp else 20.dp
    val dynamicSizeHeight = if (portraitScreenWidth < 600.dp ) 500.dp else 500.dp
    val dynamicSizeIcon = if (portraitScreenWidth < 600.dp) 40.dp else 80.dp
    val dynamicFontSize = if (portraitScreenWidth < 600.dp) 16.sp else 24.sp


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(dynamicPadding)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = {
                    navController.navigate(IceCreamShopScreen.IceCreamLayout.name) {
                        launchSingleTop = true
                    }
                },
                modifier = Modifier
                    .padding(dynamicPadding)
                    .size(dynamicSizeIcon*2,dynamicSizeIcon),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(20, 142, 204)
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.Home,
                    contentDescription = null,
                    modifier = Modifier.size(dynamicSizeIcon)
                )
            }
            Button(
                onClick = {
                    navController.navigate(IceCreamShopScreen.OrderScreen.name) {
                        launchSingleTop = true
                    }
                },
                modifier = Modifier
                    .padding(dynamicPadding)
                    .size(dynamicSizeIcon*4,dynamicSizeIcon),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(20, 142, 204)
                )
            ) {
                Text("View Orders",
                    fontSize = dynamicFontSize)
            }
        }
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
        ) {
            item {

                Box(
                    modifier = Modifier
                        .border(dynamicPadding, Color(86, 182, 230), shape = RoundedCornerShape(dynamicPadding))
                        .height(dynamicSizeHeight)
                ) {
                    LazyColumn {
                        items(addedItems) { item ->
                            Row(
                                modifier = Modifier
                                    .padding(start = dynamicPadding*2, top = dynamicPadding, end = dynamicPadding)
                                    .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Box {
                                    Column {
                                        Text(
                                            text = "${item.flavour}: ",
                                            color = Color.Black,
                                            fontSize = dynamicFontSize,
                                        )
                                        Text(
                                            text = "${item.type}, Scoops: ${item.quantity}, Cost: $${item.totalCost}",
                                            color = Color.Black,
                                            fontSize = dynamicFontSize,
                                        )
                                    }
                                }

                                Button(
                                    onClick = { onItemRemoved(item) },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(20, 142, 204)
                                    ),
                                    modifier = Modifier
                                        .padding(dynamicPadding)
                                ) {
                                    Text(
                                        text = "X",
                                        fontSize = dynamicFontSize,
                                    )
                                }
                            }
                        }
                    }
                }

                val totalCostSum = addedItems.sumOf { it.totalCost.toDouble() }
                val taxSubTotal = totalCostSum * 0.15
                val grandTotal = totalCostSum * 1.15

                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Text(
                            text = "Subtotal: ${
                                NumberFormat.getCurrencyInstance().format(totalCostSum)
                            }",
                            fontSize = dynamicFontSize,
                            modifier = Modifier.padding(top = dynamicPadding)
                        )
                        Text(
                            text = "Tax: ${NumberFormat.getCurrencyInstance().format(taxSubTotal)}",
                            fontSize = dynamicFontSize,
                            modifier = Modifier.padding(top = dynamicPadding)
                        )

                        Text(
                            text = "Grand Total: ${
                                NumberFormat.getCurrencyInstance().format(grandTotal)
                            }",
                            fontSize = dynamicFontSize,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = dynamicPadding)
                        )
                    }

                    Button(
                        onClick = {
                            scope.launch {
                                addedItems.forEach { item ->
                                    val iceCreamOrder = IceCreamOrder(
                                        flavour = item.flavour,
                                        quantity = item.quantity,
                                        totalCost = item.totalCost.toDouble(),
                                        type = item.type
                                    )
                                    iceCreamViewModel.insertOrder(iceCreamOrder)
                                }
                                onClearAll()
                            }
                        },
                        modifier = Modifier.size(dynamicSizeIcon*3,dynamicSizeIcon),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Green
                        )
                    ) {
                        Text("Confirm",
                            fontSize = dynamicFontSize)
                    }
                }
            }
        }
    }
}
