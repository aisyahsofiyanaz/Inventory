package com.example.inventory

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.inventory.ui.theme.InventoryTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.inventory.ui.InventoryScreen
import com.example.inventory.ui.ItemEntryScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            InventoryTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    InventoryApp()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun InventoryApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "inventory"
    ) {
        composable("inventory") {
            InventoryScreen(
                onAddClick = { navController.navigate("item_entry") }
            )
        }
        composable("item_entry") {
            ItemEntryScreen(
                onSaved = { navController.popBackStack() }
            )
        }
    }
}