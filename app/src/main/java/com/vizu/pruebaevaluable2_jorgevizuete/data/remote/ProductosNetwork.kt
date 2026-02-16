package com.vizu.pruebaevaluable2_jorgevizuete.data.remote

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.converter.moshi.MoshiConverterFactory

object ProductosNetwork {
    private const val URL = "https://peticiones.online/api/"

    private val moshi : Moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory()).build()

    val api : ProductosApi = Retrofit.Builder()
        .baseUrl(URL)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
        .create(ProductosApi::class.java)

    private fun getRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}