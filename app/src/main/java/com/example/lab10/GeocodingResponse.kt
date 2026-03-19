package com.example.lab10

import com.google.gson.annotations.SerializedName

data class GeocodingResponse(
    val results: List<GeoResult>?,
    val generationtime_ms: Double
)

data class GeoResult(
    val id: Int,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val elevation: Double,
    val feature_code: String,
    val country_code: String,
    val country: String,
    val population: Long,
    val timezone: String,
    val admin1_id: Int,
    val admin1: String?
)