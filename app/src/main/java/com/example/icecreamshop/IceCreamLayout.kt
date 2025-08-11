package com.example.icecreamshop

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import kotlin.math.min

@Composable
fun IceCreamLayout(
    iceCreamInfoList: List<IceCreamInfo>,
    navController: NavHostController,
    onItemAdded: (IceCreamItemData) -> Unit
) {
    val configuration = LocalConfiguration.current
    val portraitScreenWidth = min(configuration.screenWidthDp, configuration.screenHeightDp).dp
    var itemIdCounter by remember { mutableStateOf(0) }
    var flavourInput by remember { mutableStateOf("") }
    var amountInput by remember { mutableStateOf("") }
    var toastMessage by remember { mutableStateOf<String?>(null) }
    val flavour = flavourInput
    val amount = amountInput.toDoubleOrNull() ?: 0.0
    val context = LocalContext.current
    var typeInput by remember { mutableStateOf("") }
    val type = typeInput

    val dynamicPadding = if (portraitScreenWidth < 600.dp) 10.dp else 20.dp
    val dynamicSizeHeight = if (portraitScreenWidth < 600.dp) 200.dp else 400.dp
    val dynamicSizeWidth = if (portraitScreenWidth < 600.dp) 75.dp else 150.dp
    val dynamicSizeIcon = if (portraitScreenWidth < 600.dp) 40.dp else 80.dp
    val dynamicFontSize = if (portraitScreenWidth < 600.dp) 16.sp else 24.sp
    val dynamicFontSize2 = if (portraitScreenWidth < 600.dp) 16.sp else 32.sp

    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(20, 142, 204)),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(R.string.Title),
                textAlign = TextAlign.Center,
                color = Color(227, 246, 255),
                fontSize = dynamicFontSize*2,
                modifier = Modifier.padding(start = dynamicPadding, end = dynamicPadding)
            )

            Button(
                onClick = {
                    navController.navigate(IceCreamShopScreen.CartScreen.name) {
                        launchSingleTop = true
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(86, 182, 230)
                ),
                modifier = Modifier
                    .padding(dynamicPadding)
                    .size(dynamicSizeIcon*2,dynamicSizeIcon),
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.shoppingcart),
                    contentDescription = null,
                    modifier = Modifier.size(dynamicSizeIcon)
                )
            }
        }
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
        ) {
            item {
                Row(
                    modifier = Modifier
                        .padding(start = dynamicPadding, end = dynamicPadding, bottom = dynamicPadding, top = dynamicPadding)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ice_cream_app_icon),
                        contentDescription = null,
                        modifier = Modifier.size(dynamicSizeIcon)
                    )
                    Text(
                        text = "Select Flavour: ${flavourInput}",
                        fontSize = dynamicFontSize,
                        modifier = Modifier
                            .padding(start = dynamicPadding, end = dynamicPadding, bottom = dynamicPadding, top = dynamicPadding)

                    )
                }


                LazyRow(
                    modifier = Modifier
                        .padding(dynamicPadding)
                        .fillMaxWidth()
                ) {
                    items(iceCreamInfoList) { iceCreamInfo ->
                        IceCreamItem(
                            iceCreamInfo = iceCreamInfo,
                            selected = iceCreamInfo.codeName == flavourInput
                        ) {
                            flavourInput = iceCreamInfo.codeName
                        }
                    }
                }


                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = {
                            val newAmount = (amountInput.toIntOrNull() ?: 0) - 1
                            if (newAmount >= 1) {
                                amountInput = newAmount.toString()
                            } else {
                                showToast(context, "No scoops?")
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(86, 182, 230)
                        )
                    ) {
                        Text(
                            "-",
                            fontSize = dynamicFontSize*2
                        )
                    }

                    EditTextField(
                        label = R.string.icecream_quantity,
                        leadingIcon = R.drawable.ice_cream_app_icon,
                        keyboardOptions = KeyboardOptions.Default.copy(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Next
                        ),
                        value = amountInput,
                        onValueChanged = { newAmount ->
                            if (newAmount.isBlank()) {
                                amountInput = newAmount
                            } else {
                                val parsedAmount = newAmount.toIntOrNull() ?: 0
                                if (parsedAmount in 1..10) {
                                    amountInput = parsedAmount.toString()
                                } else {
                                    showToast(context, "Invalid Number of Scoops")
                                }
                            }
                        },
                        modifier = Modifier
                            .padding(start = dynamicPadding, end = dynamicPadding, bottom = dynamicPadding, top = dynamicPadding)
                            .size(dynamicSizeHeight, dynamicSizeWidth)
                    )

                    Button(
                        onClick = {
                            val newAmount = (amountInput.toIntOrNull() ?: 0) + 1
                            if (newAmount <= 10) {
                                amountInput = newAmount.toString()
                            } else {
                                showToast(context, "Max 10 Scoops")
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(86, 182, 230)
                        )
                    ) {
                        Text(
                            "+",
                            fontSize = dynamicFontSize*2
                        )
                    }
                }

                Row(
                    modifier = Modifier
                        .padding(dynamicPadding)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Type: ",
                        fontSize = dynamicFontSize2,
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )

                    listOf("Cup", "Cone", "Waffle Cone").forEach { type ->
                        val isSelected = rememberUpdatedState(typeInput == type)
                        Button(
                            onClick = {
                                typeInput = type
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isSelected.value) Color(
                                    20,
                                    142,
                                    204
                                ) else Color(86, 182, 230)
                            ),
                            modifier = Modifier
                                .padding(end = dynamicPadding)
                        ) {
                            Text(
                                type,
                                color = Color.White,
                                fontSize = dynamicFontSize2,

                                )
                        }
                    }
                }


                val total = calculateTotal(amount, flavour, iceCreamInfoList, type)

                Column (
                    modifier = Modifier
                        .padding(dynamicPadding)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = if (total.toDouble() == 0.00) {
                            stringResource(R.string.total_amount, "0.00")
                        } else {
                            stringResource(R.string.total_amount, total)
                        },
                        fontSize = dynamicFontSize*2
                    )

                    Button(
                        onClick = {
                            if (flavour.isBlank() || amount <= 0 || type.isBlank()) {
                                toastMessage = "Invalid option"
                            } else {
                                itemIdCounter += 1
                                val newItem = IceCreamItemData(
                                    id = itemIdCounter.toString(),
                                    flavour = flavour,
                                    quantity = amountInput.toIntOrNull() ?: 0,
                                    totalCost = calculateTotal(
                                        amount,
                                        flavour,
                                        iceCreamInfoList,
                                        type
                                    ),
                                    type = typeInput
                                )
                                onItemAdded(newItem)
                                flavourInput = ""
                                amountInput = ""
                                typeInput = ""

                                toastMessage = "Item added to the cart"
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(86, 182, 230)
                        ),
                        modifier = Modifier
                            .padding(dynamicPadding)
                    ) {
                        Text(
                            "Confirm",
                            fontSize = dynamicFontSize2
                        )
                    }
                    toastMessage?.let {
                        showToast(LocalContext.current, it)
                        toastMessage = null
                    }
                }
            }
        }
    }
}


fun showToast(context: android.content.Context, message: String) {
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
}


private fun calculateTotal(amount: Double, flavour: String, iceCreamInfoList: List<IceCreamInfo>, type: String): String {
    var total = 0.00
    var qunt = amount

    val iceCreamInfo = iceCreamInfoList.find { it.codeName == flavour }

    if (iceCreamInfo != null) {
        total = iceCreamInfo.cost.toFloat() * qunt
    }

    if (type == "Cup") {
        total += 1.00
    } else if (type == "Cone") {
        total += 0.50
    } else if (type == "Waffle Cone") {
        total += 1.50
    }

    return String.format("%.2f", total)
}