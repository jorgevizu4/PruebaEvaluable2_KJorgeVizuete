package com.vizu.pruebaevaluable2_jorgevizuete.data.model

import com.squareup.moshi.Json
import kotlinx.serialization.Serializable

@Serializable
data class Producto(
    @Json(name = "_id")
    val id : String? = null,
    @Json(name = "name")
    val name : String? = null,
    @Json(name = "description")
    val description : String? = null,
    @Json(name = "price")
    val price : Double? = null,
    @Json(name = "category")
    val category : String? = null,
    @Json(name = "image")
    val image : String? = null,
    @Json(name = "active")
    val active : Boolean? = false
)
