package com.example.foodwastagetracker5.data


import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface FoodItemDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: FoodItem)

    @Delete
    suspend fun deleteItem(item: FoodItem)

    @Query("SELECT * FROM food_items ORDER BY expiryDate ASC")
    fun getAllItems(): kotlinx.coroutines.flow.Flow<List<FoodItem>>


    @Query("UPDATE food_items SET expiryDate = :newExpiryDateMillis WHERE id = :itemId")
    suspend fun updateExpiryDate(itemId: Long, newExpiryDateMillis: Long)

    @Query("UPDATE food_items SET category = :newCategory WHERE id = :itemId")
    suspend fun updateCategory(itemId: Long, newCategory: String)

    @Update
    suspend fun updateItem(item: FoodItem) // Updates all fields
}
