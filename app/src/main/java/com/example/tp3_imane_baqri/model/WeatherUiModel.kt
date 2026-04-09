package com.example.tp3_imane_baqri.model

data class WeatherUiModel(
    val city: String,
    val temperature: Double,
    val minTemperature: Double,
    val maxTemperature: Double,
    val feelsLike: Double,
    val humidity: Int,
    val pressure: Int,
    val windSpeed: Double,
    val title: String,
    val description: String,
    val iconUrl: String
)