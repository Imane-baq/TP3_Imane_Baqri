package com.example.tp3_imane_baqri.model

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    val name: String,
    val weather: List<WeatherDescription>,
    val main: MainInfo,
    val wind: WindInfo
)

data class WeatherDescription(
    val main: String,
    val description: String,
    val icon: String
)

data class MainInfo(
    val temp: Double,
    @SerializedName("feels_like") val feelsLike: Double,
    @SerializedName("temp_min") val tempMin: Double,
    @SerializedName("temp_max") val tempMax: Double,
    val pressure: Int,
    val humidity: Int
)

data class WindInfo(
    val speed: Double
)