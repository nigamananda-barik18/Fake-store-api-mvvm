package com.example.apicall.repository

import com.example.apicall.api.ApiService

class ProductRepository(
    private val apiService: ApiService
) {

    suspend fun getProducts(): List<com.example.apicall.model.Product> {
        return apiService.getProducts()
    }
}