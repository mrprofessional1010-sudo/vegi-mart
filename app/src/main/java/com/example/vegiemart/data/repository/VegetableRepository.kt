package com.example.vegiemart.data.repository

import com.example.vegiemart.data.mock.MockData
import com.example.vegiemart.data.model.Vegetable
import kotlinx.coroutines.delay

class VegetableRepository {

    suspend fun getVegetables(): Result<List<Vegetable>> {
        delay(800) // Simulate network latency
        return Result.success(MockData.vegetables)
    }
}
