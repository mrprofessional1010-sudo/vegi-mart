package com.example.vegiemart.ui.cart

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.map
import androidx.lifecycle.viewModelScope
import com.example.vegiemart.data.model.CartItem
import com.example.vegiemart.data.repository.CartRepository
import kotlinx.coroutines.launch

class CartViewModel(private val repository: CartRepository) : ViewModel() {

    val cartItems: LiveData<List<CartItem>> = repository.cartItems.asLiveData()
    val cartCount: LiveData<Int> = repository.cartCount.asLiveData()

    val subtotal: LiveData<Double> = cartItems.map { items ->
        items.sumOf { it.price * it.quantity }
    }

    val deliveryCharge: LiveData<Double> = subtotal.map { total ->
        if (total >= 500) 0.0 else 40.0
    }

    val totalAmount: LiveData<Double> = subtotal.map { sub ->
        sub + (if (sub >= 500) 0.0 else 40.0)
    }

    fun updateQuantity(item: CartItem, newQuantity: Int) {
        viewModelScope.launch {
            repository.updateQuantity(item, newQuantity)
        }
    }

    fun removeItem(item: CartItem) {
        viewModelScope.launch {
            repository.removeItem(item)
        }
    }
}

class CartViewModelFactory(private val repository: CartRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CartViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CartViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
