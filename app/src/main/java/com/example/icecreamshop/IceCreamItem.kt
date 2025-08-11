package com.example.icecreamshop

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.min


@Composable
fun IceCreamItem(iceCreamInfo: IceCreamInfo, selected: Boolean, onItemSelected: () -> Unit) {
    val configuration = LocalConfiguration.current
    val portraitScreenWidth = min(configuration.screenWidthDp, configuration.screenHeightDp).dp

    val dynamicPadding = if (portraitScreenWidth < 600.dp) 10.dp else 20.dp
    val dynamicSizeHeight = if (portraitScreenWidth < 600.dp ) 250.dp else 500.dp
    val dynamicSizeWidth = if (portraitScreenWidth < 600.dp) 50.dp else 100.dp
    val dynamicSizeHeightText = if (portraitScreenWidth < 600.dp) 300.dp else 600.dp
        val dynamicFontSize = if (portraitScreenWidth < 600.dp) 20.sp else 32.sp

    Column (
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Box(
            modifier = Modifier
                .padding(10.dp)
                .clickable { onItemSelected() }
                .border(
                    if (selected) dynamicPadding else dynamicPadding/2,
                    if (selected) Color(20, 142, 204) else Color(86, 182, 230),
                    shape = RoundedCornerShape(dynamicPadding)
                )
        ) {
            Image(
                painter = painterResource(id = iceCreamInfo.drawableRes),
                contentDescription = null,
                modifier = Modifier
                    .size(dynamicSizeHeight)
            )
            Column {
                Text(
                    text = iceCreamInfo.codeName,
                    fontSize = dynamicFontSize,
                    modifier = Modifier.padding(dynamicPadding),
                    color = if (selected) Color(20, 142, 204) else Color(86, 182, 230)
                )
            }
        }
        Text(
            text = iceCreamInfo.description,
            fontSize = dynamicFontSize,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .width(dynamicSizeHeightText)
                .height(dynamicSizeWidth)
                .wrapContentWidth(Alignment.Start),
            color = if (selected) Color(20, 142, 204) else Color(86, 182, 230)
        )
    }
}