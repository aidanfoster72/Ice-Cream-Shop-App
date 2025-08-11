package com.example.icecreamshop

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import kotlin.math.min


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditTextField(
    @StringRes label: Int,
    @DrawableRes leadingIcon: Int,
    keyboardOptions: KeyboardOptions,
    value: String,
    onValueChanged: (String) -> Unit,
    modifier: Modifier = Modifier,

    ) {
    val configuration = LocalConfiguration.current
    val portraitScreenWidth = min(configuration.screenWidthDp, configuration.screenHeightDp).dp

    val dynamicSizeIcon = if (portraitScreenWidth < 600.dp) 50.dp else 100.dp
    val dynamicSizeFont = if (portraitScreenWidth < 600.dp) 16.sp else 32.sp

    TextField(
        value = value,
        singleLine = true,
        leadingIcon = {
            Icon(
                painter = painterResource(id = leadingIcon),
                contentDescription = null,
                modifier = Modifier.size(dynamicSizeIcon)
            )
        },
        modifier = modifier,
        onValueChange = onValueChanged,
        label = { Text(stringResource(label), style = TextStyle(fontSize = dynamicSizeFont)) },
        textStyle = TextStyle(fontSize = dynamicSizeFont),
        keyboardOptions = keyboardOptions,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = androidx.compose.ui.graphics.Color(210, 235, 247),
            unfocusedContainerColor = androidx.compose.ui.graphics.Color(210, 235, 247),
            disabledContainerColor = androidx.compose.ui.graphics.Color(210, 235, 247),
        )
        )
}

