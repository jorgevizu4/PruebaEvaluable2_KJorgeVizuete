package com.vizu.pruebaevaluable2_jorgevizuete.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImagePainter
import coil.compose.rememberAsyncImagePainter
import com.vizu.pruebaevaluable2_jorgevizuete.data.model.Producto
import com.vizu.pruebaevaluable2_jorgevizuete.presentation.viewmodel.ProductoViewModel
import com.vizu.pruebaevaluable2_jorgevizuete.presentation.viewmodel.UiState

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ProductoListScreen(vm: ProductoViewModel) {
    when (val state = vm.stateProducto) {
        UiState.Loading -> Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }

        is UiState.Error -> Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(text = "Error: No se han podido cargar los productos")
                Spacer(Modifier.height(12.dp))
                Row {
                    Spacer(Modifier.weight(1f))
                    Button(onClick = { vm.getProductos() }) {
                        Text("Reintentar")
                    }
                }
            }
        }
        is UiState.Success -> {
            Scaffold(
                topBar = {
                    TopAppBar(title = { Text("Productos") })
                }
            ) { innerPadding ->
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(state.data) { producto ->
                        ProductoItem(producto)
                    }
                }


            }
        }
    }
}

@Composable
fun ProductoItem(producto: Producto){
    val imgUrl = buildImageUrl(producto.image)
    val painter = rememberAsyncImagePainter(imgUrl)

    Card {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                when (painter.state) {
                    is AsyncImagePainter.State.Loading -> {
                        CircularProgressIndicator(strokeWidth = 2.dp)
                    }

                    is AsyncImagePainter.State.Error -> {
                        Text("IMG", style = MaterialTheme.typography.labelSmall)
                    }

                    else -> Unit
                }

                Image(
                    painter = painter,
                    contentDescription = producto.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
            Spacer(Modifier.width(12.dp))



            Column(Modifier.weight(1f)) {
                Text(
                    text = producto.name ?: "Producto sin nombre",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = producto.description ?: "Producto sin descripción",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Precio: ${producto.price}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

private fun buildImageUrl(image: String?): String? {
    if (image.isNullOrEmpty()) return null

    return if (image.startsWith("http")) {
        image
    } else {
        null
    }
}
