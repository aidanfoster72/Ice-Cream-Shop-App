package com.example.icecreamshop

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class IceCreamViewModelFactory(private val repository: IceCreamRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(IceCreamViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return IceCreamViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
