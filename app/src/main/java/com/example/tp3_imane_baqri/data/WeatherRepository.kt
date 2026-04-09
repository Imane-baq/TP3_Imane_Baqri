package com.example.tp3_imane_baqri.data

import com.example.tp3_imane_baqri.model.WeatherUiModel
import com.example.tp3_imane_baqri.network.WeatherApiService

class WeatherRepository(
    private val apiService: WeatherApiService
) {

    suspend fun fetchWeatherForQuebec(apiKey: String): WeatherUiModel? {
        val response = apiService.getCurrentWeather(
            city = "Quebec,CA",
            apiKey = apiKey
        )

        val weather = response.weather.firstOrNull() ?: return null

        return WeatherUiModel(
            city = if (response.name.isBlank()) "Québec" else response.name,
            temperature = response.main.temp,
            minTemperature = response.main.tempMin,
            maxTemperature = response.main.tempMax,
            feelsLike = response.main.feelsLike,
            humidity = response.main.humidity,
            pressure = response.main.pressure,
            windSpeed = response.wind.speed,
            title = weather.main,
            description = weather.description.replaceFirstChar { it.uppercase() },
            iconUrl = "https://openweathermap.org/img/wn/${weather.icon}@4x.png"
        )
    }
}