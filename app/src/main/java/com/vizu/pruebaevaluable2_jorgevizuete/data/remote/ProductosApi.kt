package com.vizu.pruebaevaluable2_jorgevizuete.data.remote

import com.vizu.pruebaevaluable2_jorgevizuete.data.model.PagedResponse
import com.vizu.pruebaevaluable2_jorgevizuete.data.model.Producto
import retrofit2.http.GET
import retrofit2.http.Query

interface ProductosApi {
    @GET("products")
    suspend fun getProductos(
        @Query("page") page: Int = 1
    ): PagedResponse<Producto>
}