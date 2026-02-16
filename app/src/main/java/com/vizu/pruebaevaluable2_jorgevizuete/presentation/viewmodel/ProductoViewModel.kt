package com.vizu.pruebaevaluable2_jorgevizuete.presentation.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vizu.pruebaevaluable2_jorgevizuete.data.model.Producto
import com.vizu.pruebaevaluable2_jorgevizuete.data.remote.ProductosNetwork
import com.vizu.pruebaevaluable2_jorgevizuete.data.repository.ProductoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ProductoViewModel: ViewModel() {
    private val repository = ProductoRepository(ProductosNetwork.api)

    var stateProducto by mutableStateOf<UiState<List<Producto>>>(UiState.Loading)
        private set

    init {
        getProductos()
    }

    /*fun getProductos(page: Int = 1) {
        viewModelScope.launch(Dispatchers.IO) {
            stateProducto = try {
                Log.d("ProductoViewModel", "getProductos: $page")
                UiState.Success(repository.getProductos(page))
            } catch (e: Exception) {
                UiState.Error(e.message.toString())
            }
        }
    }*/
    fun getProductos(page: Int = 1) {
        viewModelScope.launch(Dispatchers.IO) { // 1. Segundo plano para la red
            try {
                // El repo ya te da la List<Producto> directamente
                val listaProductos = repository.getProductos(page)

                withContext(Dispatchers.Main) { // 2. IMPORTANTE: Volver al Main
                    // Actualizamos el estado con la lista
                    stateProducto = UiState.Success(listaProductos)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    stateProducto = UiState.Error(e.message ?: "Error desconocido")
                }
            }
        }
    }
}
