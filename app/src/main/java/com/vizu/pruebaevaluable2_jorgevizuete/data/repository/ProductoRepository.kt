package com.vizu.pruebaevaluable2_jorgevizuete.data.repository

import com.vizu.pruebaevaluable2_jorgevizuete.data.model.Producto
import com.vizu.pruebaevaluable2_jorgevizuete.data.remote.ProductosApi

class ProductoRepository(
    private val api: ProductosApi
) {
    suspend fun getProductos(page: Int = 1): List<Producto> =
        api.getProductos(page).results
}