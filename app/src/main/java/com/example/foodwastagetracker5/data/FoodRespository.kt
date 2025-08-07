package com.example.foodwastagetracker5.data


import kotlinx.coroutines.flow.Flow

class FoodRepository(private val dao: FoodItemDao) {

    fun getAllItems() = dao.getAllItems()


    suspend fun insertItem(item: FoodItem) {
        dao.insertItem(item)
    }

    suspend fun deleteItem(item: FoodItem) {
        dao.deleteItem(item)
    }

    suspend fun updateExpiryDate(itemId: Long, newExpiryDateMillis: Long) {
        dao.updateExpiryDate(itemId, newExpiryDateMillis)
    }

    suspend fun updateCategory(itemId: Long, newCategory: String) {
        dao.updateCategory(itemId, newCategory)
    }

    suspend fun updateItem(item: FoodItem) {
        dao.updateItem(item)
    }
}
