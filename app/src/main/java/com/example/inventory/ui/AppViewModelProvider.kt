package com.example.inventory.ui

import android.app.Application
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.inventory.data.ItemDatabase
import com.example.inventory.data.ItemRepository

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as Application)
            val itemDao = ItemDatabase.getDatabase(application).itemDao()
            val repository = ItemRepository(itemDao)
            InventoryViewModel(repository)
        }
    }
}