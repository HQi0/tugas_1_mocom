package com.example.codelab

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AppViewModel : ViewModel() {
    private val _username = MutableStateFlow("")
    val username: StateFlow<String> = _username.asStateFlow()
    private val _items = MutableStateFlow<List<Item>>(emptyList())
    val items: StateFlow<List<Item>> = _items.asStateFlow()

    fun loginUser(name: String) {
        _username.value = name
    }

    fun addItem(name: String, quantity: Int) {
        val newItem = Item(name = name, quantity = quantity)

        _items.update { currentList ->
            currentList + newItem
        }
    }
}