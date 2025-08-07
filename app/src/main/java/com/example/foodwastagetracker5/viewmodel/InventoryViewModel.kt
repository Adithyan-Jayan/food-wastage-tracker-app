package com.example.foodwastagetracker5.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodwastagetracker5.data.FoodItem
import com.example.foodwastagetracker5.data.FoodRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

class InventoryViewModel(private val repository: FoodRepository) : ViewModel() {

    private val _allItems = MutableStateFlow<List<FoodItem>>(emptyList())
    val allItems: StateFlow<List<FoodItem>> = _allItems.asStateFlow()

    val items: StateFlow<List<FoodItem>> = allItems

    val expiredItems: StateFlow<List<FoodItem>> = allItems.map { list ->
        val today = LocalDate.now()
        list.filter { item ->
            val expiryDate = Instant.ofEpochMilli(item.expiryDate)
                .atZone(ZoneId.systemDefault())
                .toLocalDate()
            expiryDate.isBefore(today)
        }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val expiringItems: StateFlow<List<FoodItem>> = allItems.map { list ->
        val today = LocalDate.now()
        list.filter { item ->
            val expiryDate = Instant.ofEpochMilli(item.expiryDate)
                .atZone(ZoneId.systemDefault())
                .toLocalDate()
            val daysLeft = java.time.temporal.ChronoUnit.DAYS.between(today, expiryDate)
            daysLeft in 0..3
        }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    init {
        loadAllItems()
    }

    private fun loadAllItems() {
        viewModelScope.launch {
            repository.getAllItems().collect { items ->
                _allItems.value = items
            }
        }
    }

    fun addItem(item: FoodItem) {
        viewModelScope.launch { repository.insertItem(item) }
    }

    fun deleteItem(item: FoodItem) {
        viewModelScope.launch { repository.deleteItem(item) }
    }

    fun updateExpiryDate(itemId: Long, newExpiryDateMillis: Long) {
        viewModelScope.launch { repository.updateExpiryDate(itemId, newExpiryDateMillis) }
    }

    fun updateCategory(itemId: Long, newCategory: String) {
        viewModelScope.launch { repository.updateCategory(itemId, newCategory) }
    }
}
