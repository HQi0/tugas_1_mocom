package com.example.codelab

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Detail : Screen("detail")
    object AddItem : Screen("add_item")
}