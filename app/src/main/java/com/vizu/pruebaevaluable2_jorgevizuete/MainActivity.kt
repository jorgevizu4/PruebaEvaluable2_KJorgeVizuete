package com.vizu.pruebaevaluable2_jorgevizuete

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.vizu.pruebaevaluable2_jorgevizuete.presentation.viewmodel.ProductoViewModel
import com.vizu.pruebaevaluable2_jorgevizuete.ui.screens.ProductoListScreen
import com.vizu.pruebaevaluable2_jorgevizuete.ui.theme.PruebaEvaluable2_JorgeVizueteTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("ViewModelConstructorInComposable")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PruebaEvaluable2_JorgeVizueteTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    ProductoListScreen(
                        vm = ProductoViewModel()
                    )
                }
            }
        }
    }
}

