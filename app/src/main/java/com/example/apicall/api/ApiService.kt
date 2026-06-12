package com.example.apicall.api

import com.example.apicall.model.Product
import retrofit2.http.GET

interface ApiService {

    @GET("products")
    suspend fun getProducts(): List<Product>
}