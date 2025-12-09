package com.example.inventory.ui.home

import androidx.lifecycle.ViewModel
import com.example.inventory.data.ItemsRepository // <-- CRITICAL IMPORT

/**
 * ViewModel to retrieve all items in the Room database.
 */
class HomeViewModel(private val itemsRepository: ItemsRepository) : ViewModel() {
    // The rest of the logic will be implemented in later codelab steps.
}