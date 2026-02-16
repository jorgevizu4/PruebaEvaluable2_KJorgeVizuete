package com.vizu.pruebaevaluable2_jorgevizuete.data.model

import com.squareup.moshi.Json

data class PagedResponse<T>(
    val page: Int? = 1,
    @Json(name = "results") val results:List<T> = emptyList()
)
