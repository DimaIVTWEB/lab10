package com.example.lab10

import com.google.gson.annotations.SerializedName

data class WeatherData(
    val latitude: Double,
    val longitude: Double,
    val timezone: String,
    val current: CurrentWeather
)

data class CurrentWeather(
    val time: String,
    val interval: Int,
    @SerializedName("temperature_2m") val temperature: Float,
    @SerializedName("relative_humidity_2m") val relativeHumidity2m: Int,
    @SerializedName("apparent_temperature") val apparentTemperature: Float,
    @SerializedName("is_day") val isDay: Int,
    @SerializedName("precipitation") val precipitation: Float,
    @SerializedName("weather_code") val weatherCode: Int,
    @SerializedName("cloud_cover") val cloudCover: Int,
    @SerializedName("wind_speed_10m") val windSpeed10m: Float
)