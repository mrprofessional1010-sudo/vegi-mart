package com.example.vegiemart.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.vegiemart.data.model.CartItem
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {
    @Query("SELECT * FROM cart_items ORDER BY timestamp DESC")
    fun getAllCartItems(): Flow<List<CartItem>>
    
    @Query("SELECT COUNT(*) FROM cart_items")
    fun getCartCount(): Flow<Int>
    
    @Query("SELECT * FROM cart_items WHERE vegetableId = :id LIMIT 1")
    suspend fun getCartItemById(id: String): CartItem?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCartItem(item: CartItem)
    
    @Update
    suspend fun updateCartItem(item: CartItem)
    
    @Delete
    suspend fun deleteCartItem(item: CartItem)
    
    @Query("DELETE FROM cart_items")
    suspend fun clearCart()
}
