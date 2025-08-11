package com.example.icecreamshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dao = IceCreamDatabase.getInstance(application).iceCreamOrderDao()
        val repository = IceCreamRepository(dao)
        val viewModelFactory = IceCreamViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, viewModelFactory).get(IceCreamViewModel::class.java)

        setContent {
            IceCreamApp(viewModel)
        }
    }
}
