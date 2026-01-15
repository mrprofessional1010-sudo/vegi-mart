package com.example.vegiemart.data.repository

import com.example.vegiemart.data.local.dao.CartDao
import com.example.vegiemart.data.model.CartItem
import com.example.vegiemart.data.model.Vegetable
import kotlinx.coroutines.flow.Flow

class CartRepository(private val cartDao: CartDao) {
    val cartItems: Flow<List<CartItem>> = cartDao.getAllCartItems()
    val cartCount: Flow<Int> = cartDao.getCartCount()
    
    suspend fun addToCart(vegetable: Vegetable) {
        val existingItem = cartDao.getCartItemById(vegetable.id)
        if (existingItem != null) {
            existingItem.quantity++
            cartDao.updateCartItem(existingItem)
        } else {
            val newItem = CartItem(
                vegetableId = vegetable.id,
                name = vegetable.name,
                price = vegetable.price,
                unit = vegetable.unit,
                imageUrl = vegetable.imageUrl,
                quantity = 1
            )
            cartDao.insertCartItem(newItem)
        }
    }
    
    suspend fun updateQuantity(item: CartItem, newQuantity: Int) {
        if (newQuantity > 0) {
            item.quantity = newQuantity
            cartDao.updateCartItem(item)
        } else {
            cartDao.deleteCartItem(item)
        }
    }
    
    suspend fun removeItem(item: CartItem) {
        cartDao.deleteCartItem(item)
    }
    
    suspend fun clearCart() {
        cartDao.clearCart()
    }
}
