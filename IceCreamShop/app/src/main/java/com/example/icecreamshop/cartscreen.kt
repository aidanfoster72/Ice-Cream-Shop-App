package com.example.icecreamshop


import android.widget.Toast
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.icecreamshop.ui.theme.IceCreamShopTheme
import java.text.NumberFormat
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController





enum class IceCreamShopScreen {
    IceCreamLayout,
    CartScreen
}




data class IceCreamItemData(
    val id: String,
    val flavour: String,
    val quantity: Int,
    val totalCost: String,
    val type: String
)

data class IceCreamInfo(
    val codeName: String,
    val description: String,
    val cost: String,
    val drawableRes: Int
)



val iceCreamInfoList = listOf(
    IceCreamInfo( "Vanilla Gorilla", "Classic vanilla flavour made with love", "2.99", R.drawable.vin),
    IceCreamInfo("Choco Loco", "Classic chocolate flavour with chocolate chunks","2.99", R.drawable.choc),
    IceCreamInfo("Dough!","Vanilla and chocolate ice cream with chunks of cookie dough","3.49", R.drawable.chocchipcook),
    IceCreamInfo("Cookie Monster","Blueberry ice cream with cookie dough and Oreo","3.49", R.drawable.cookmon),
    IceCreamInfo("Oreo Overload", "Vanilla ice cream with Oreo chunks","3.49", R.drawable.oreo),
    IceCreamInfo( "Strawberry Cheesecake", "Strawberry ice cream with cheesecake","4.29", R.drawable.strewches),
    IceCreamInfo( "Pumpkinnn!","Pumpkin ice cream with pie crust pieces","3.49", R.drawable.punpie),
    IceCreamInfo( "Pistach Eh Yo!","Pistachio ice cream with pistachios","3.99", R.drawable.stash),
    IceCreamInfo( "Peaz Nutz","Vanilla ice cream with peanut butter cups","3.99", R.drawable.peanutz),
    IceCreamInfo( "Chocoholic Cherry","Chocolate ice cream with cherry pieces","3.79", R.drawable.cherrychoc),
    IceCreamInfo("Caramelicious","Caramel ice cream with cheesecake chunks","3.49", R.drawable.carcheschoc),
    IceCreamInfo("Churr Eh Bro","Cinnamon ice cream with churro chunks","3.99", R.drawable.chur),
    IceCreamInfo("Foster Bonanza", "Banana ice cream with caramel swirls","4.29", R.drawable.fosban),
    IceCreamInfo( "Caramel Buzzin","Coffee ice cream with caramel swirls","3.49", R.drawable.cofchoc),
    IceCreamInfo("Boston Cream", "Vanilla ice cream with Boston Cream chunks","4.29", R.drawable.boston),
    IceCreamInfo("Pie Paradise","Vanilla ice cream with pie crust pieces","3.49", R.drawable.vincook),
    IceCreamInfo( "Nutty Chocolatey", "Chocolate ice cream with mixed nuts","3.99", R.drawable.chocnutz),
    IceCreamInfo( "Brownie Blast", "Caramel ice cream with brownie chunks","3.99", R.drawable.carchoc),
    IceCreamInfo( "Crazy Cone", "Chocolate ice cream with waffle cone pieces","3.49", R.drawable.carchoccone),
    IceCreamInfo( "Minty Madness", "Mint ice cream with brownie chunks","3.99", R.drawable.mintbrown)
)






@Composable
fun IceCreamApp() {
    val navController = rememberNavController()
    val addedIceCreamItems = remember { mutableStateOf(emptyList<IceCreamItemData>()) }

    NavHost(
        navController = navController,
        startDestination = IceCreamShopScreen.IceCreamLayout.name
    ) {
        composable(route = IceCreamShopScreen.IceCreamLayout.name) {
            IceCreamLayout(
                iceCreamInfoList = iceCreamInfoList,
                navController = navController,
                onItemAdded = { newItem: IceCreamItemData ->
                    addedIceCreamItems.value = addedIceCreamItems.value + newItem
                }
            )
        }
        composable(route = IceCreamShopScreen.CartScreen.name) {
            CartScreen(
                onBackPressed = { navController.navigateUp() },
                addedItems = addedIceCreamItems.value,
                onItemRemoved = { removedItem ->
                    addedIceCreamItems.value = addedIceCreamItems.value.filterNot { it == removedItem }
                },
                onClearAll = {
                    addedIceCreamItems.value = emptyList()
                }
            )
        }
    }
}






@Composable
fun CartScreen(
    onBackPressed: () -> Unit,
    addedItems: List<IceCreamItemData>,
    onItemRemoved: (IceCreamItemData) -> Unit,
    onClearAll: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Button(
            onClick = onBackPressed,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(20, 142, 204)
            )
        ) {
            Text("Back to Shop")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .border(5.dp, Color(86, 182, 230), shape = RoundedCornerShape(10.dp))
                .height(600.dp)
        ) {
            LazyColumn {
                items(addedItems) { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 10.dp, top = 10.dp, end = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Box {
                            Column {
                                Text(
                                    text = "${item.flavour}: ",
                                    color = Color.Black,
                                    fontSize = 17.sp,
                                )
                                Text(
                                    text = "${item.type}, Scoops: ${item.quantity}, Cost: $${item.totalCost}",
                                    color = Color.Black,
                                    fontSize = 13.sp,
                                )
                            }
                        }

                        Button(
                            onClick = { onItemRemoved(item) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(20, 142, 204)
                            ),
                            modifier = Modifier
                                .size(60.dp, 40.dp)
                        ) {
                            Text(
                                text = "X",
                                fontSize = 17.sp,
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
            verticalAlignment = Alignment.CenterVertically,
        ){
            Column{
                Text(
                    text = "Subtotal: ${NumberFormat.getCurrencyInstance().format(totalCostSum)}",
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 10.dp)
                )
                Text(
                    text = "Tax: ${NumberFormat.getCurrencyInstance().format(taxSubTotal)}",
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 5.dp)
                )

                Text(
                    text = "Grand Total: ${NumberFormat.getCurrencyInstance().format(grandTotal)}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 5.dp)
                )
            }

            Spacer(modifier = Modifier.width(75.dp))

            Button(
                onClick = onClearAll,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red
                ),
            ) {
                Text(
                    "Clear All",
                    fontSize = 20.sp
                )
            }
        }
    }
}



@Composable
fun IceCreamLayout(
    iceCreamInfoList: List<IceCreamInfo>,
    navController: NavHostController,
    onItemAdded: (IceCreamItemData) -> Unit
) {
    var itemIdCounter by remember { mutableStateOf(0) }
    var flavourInput by remember { mutableStateOf("") }
    var amountInput by remember { mutableStateOf("") }
    var toastMessage by remember { mutableStateOf<String?>(null) }
    val flavour = flavourInput
    val amount = amountInput.toDoubleOrNull() ?: 0.0
    val context = LocalContext.current
    var typeInput by remember { mutableStateOf("") }
    val type = typeInput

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
                fontSize = 35.sp,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp)
            )

            Button(
                onClick = {
                    navController.navigate(IceCreamShopScreen.CartScreen.name) {
                        launchSingleTop = true
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(86,182,230)
                ),
                modifier = Modifier
                    .padding(end = 16.dp)
                    .size(80.dp, 40.dp),
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.shoppingcart),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        Row(
            modifier = Modifier
                .padding(start = 10.dp, end = 10.dp, bottom = 10.dp, top = 10.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ice_cream_app_icon),
                contentDescription = null,
                modifier = Modifier.size(40.dp)
            )
            Text(
                text = "Select Flavour: ${flavourInput}",
                fontSize = 15.sp,
                modifier = Modifier
                    .padding(start = 10.dp, end = 10.dp, bottom = 10.dp, top = 10.dp)

            )
        }


        LazyRow(
            modifier = Modifier
                .padding(10.dp)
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
                Text("-",
                    fontSize = 30.sp)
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
                    .padding(start = 10.dp, end = 10.dp, bottom = 10.dp, top = 10.dp)
                    .size(200.dp, 75.dp)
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
                Text("+",
                    fontSize = 30.sp)
            }
        }

        Row(
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Type: ",
                fontSize = 20.sp,
                modifier = Modifier.align(Alignment.CenterVertically))
            Spacer(modifier = Modifier.width(8.dp))

            listOf("Cup", "Cone", "Waffle Cone").forEach { type ->
                val isSelected = rememberUpdatedState(typeInput == type)
                Button(
                    onClick = {
                        typeInput = type
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSelected.value) Color(20, 142, 204) else Color(86, 182, 230)
                    ),
                    modifier = Modifier
                        .padding(end = 10.dp)
                ) {
                    Text(
                        type,
                        color = Color.White,
                        fontSize = 15.sp,

                    )
                }
            }
        }


        val total = calculateTotal(amount, flavour, iceCreamInfoList, type)

        Text(
            text = if (total.toDouble() == 0.00) {
                stringResource(R.string.total_amount, "0.00")
            } else {
                stringResource(R.string.total_amount, total)
            },
            fontSize = 20.sp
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
                        totalCost = calculateTotal(amount,flavour, iceCreamInfoList, type),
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
                .padding(16.dp)
                .size(200.dp, 50.dp)
        ) {
            Text("Confirm",
                fontSize = 20.sp)
        }
        toastMessage?.let {
            showToast(LocalContext.current, it)
            toastMessage = null
        }
    }
}


@Composable
fun IceCreamItem(iceCreamInfo: IceCreamInfo, selected: Boolean, onItemSelected: () -> Unit) {
    Column (
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Box(
            modifier = Modifier
                .padding(10.dp)
                .clickable { onItemSelected() }
                .border(
                    if (selected) 10.dp else 5.dp,
                    if (selected) Color(20, 142, 204) else Color(86, 182, 230),
                    shape = RoundedCornerShape(10.dp)
                )
        ) {
            Image(
                painter = painterResource(id = iceCreamInfo.drawableRes),
                contentDescription = null,
                modifier = Modifier
                    .size(250.dp)
            )
            Column {
                Text(
                    text = iceCreamInfo.codeName,
                    fontSize = 20.sp,
                    modifier = Modifier.padding(16.dp),
                    color = if (selected) Color(20, 142, 204) else Color(86, 182, 230)
                )
            }
        }
        Text(
            text = iceCreamInfo.description,
            fontSize = 20.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .width(300.dp)
                .height(50.dp)
                .wrapContentWidth(Alignment.Start),
            color = if (selected) Color(20, 142, 204) else Color(86, 182, 230)
        )
    }
}



@Composable
fun EditTextField(
    @StringRes label: Int,
    @DrawableRes leadingIcon: Int,
    keyboardOptions: KeyboardOptions,
    value: String,
    onValueChanged: (String) -> Unit,
    modifier: Modifier = Modifier,

) {
    TextField(
        value = value,
        singleLine = true,
        leadingIcon = {
            Icon(
                painter = painterResource(id = leadingIcon),
                contentDescription = null,
                modifier = Modifier.size(50.dp)
            )
        },
        modifier = modifier,
        onValueChange = onValueChanged,
        label = { Text(stringResource(label)) },
        keyboardOptions = keyboardOptions,

    )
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



@Preview(showBackground = true)
@Composable
fun IceCreamLayoutPreview() {
    IceCreamShopTheme {
        val navController = rememberNavController()
        IceCreamLayout(iceCreamInfoList, navController) { newItem ->
        }
    }
}

