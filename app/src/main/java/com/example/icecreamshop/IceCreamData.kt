package com.example.icecreamshop

import androidx.annotation.DrawableRes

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
    @DrawableRes val drawableRes: Int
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
