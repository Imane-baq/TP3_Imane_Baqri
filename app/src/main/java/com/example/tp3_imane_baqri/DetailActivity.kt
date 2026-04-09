package com.example.tp3_imane_baqri

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.tp3_imane_baqri.databinding.ActivityDetailBinding
import com.example.tp3_imane_baqri.model.WeatherUiModel

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val weather = readWeatherFromIntent()
        displayWeather(weather)

        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun displayWeather(weather: WeatherUiModel) {
        binding.tvDetailCity.text = weather.city
        binding.tvDetailCondition.text = weather.description
        binding.tvMinTempValue.text = getString(R.string.temperature_format, weather.minTemperature)
        binding.tvMaxTempValue.text = getString(R.string.temperature_format, weather.maxTemperature)
        binding.tvFeelsLikeValue.text = getString(R.string.temperature_format, weather.feelsLike)
        binding.tvHumidityValue.text = getString(R.string.humidity_format, weather.humidity)
        binding.tvWindValue.text = getString(R.string.wind_format, weather.windSpeed)
        binding.tvPressureValue.text = getString(R.string.pressure_format, weather.pressure)
    }

    private fun readWeatherFromIntent(): WeatherUiModel {
        return WeatherUiModel(
            city = intent.getStringExtra(EXTRA_CITY).orEmpty(),
            temperature = intent.getDoubleExtra(EXTRA_TEMPERATURE, 0.0),
            minTemperature = intent.getDoubleExtra(EXTRA_TEMP_MIN, 0.0),
            maxTemperature = intent.getDoubleExtra(EXTRA_TEMP_MAX, 0.0),
            feelsLike = intent.getDoubleExtra(EXTRA_FEELS_LIKE, 0.0),
            humidity = intent.getIntExtra(EXTRA_HUMIDITY, 0),
            pressure = intent.getIntExtra(EXTRA_PRESSURE, 0),
            windSpeed = intent.getDoubleExtra(EXTRA_WIND_SPEED, 0.0),
            title = intent.getStringExtra(EXTRA_TITLE).orEmpty(),
            description = intent.getStringExtra(EXTRA_DESCRIPTION).orEmpty(),
            iconUrl = intent.getStringExtra(EXTRA_ICON_URL).orEmpty()
        )
    }

    companion object {
        private const val EXTRA_CITY = "extra_city"
        private const val EXTRA_TEMPERATURE = "extra_temperature"
        private const val EXTRA_TEMP_MIN = "extra_temp_min"
        private const val EXTRA_TEMP_MAX = "extra_temp_max"
        private const val EXTRA_FEELS_LIKE = "extra_feels_like"
        private const val EXTRA_HUMIDITY = "extra_humidity"
        private const val EXTRA_PRESSURE = "extra_pressure"
        private const val EXTRA_WIND_SPEED = "extra_wind_speed"
        private const val EXTRA_TITLE = "extra_title"
        private const val EXTRA_DESCRIPTION = "extra_description"
        private const val EXTRA_ICON_URL = "extra_icon_url"

        fun newIntent(context: Context, weather: WeatherUiModel): Intent {
            return Intent(context, DetailActivity::class.java).apply {
                putExtra(EXTRA_CITY, weather.city)
                putExtra(EXTRA_TEMPERATURE, weather.temperature)
                putExtra(EXTRA_TEMP_MIN, weather.minTemperature)
                putExtra(EXTRA_TEMP_MAX, weather.maxTemperature)
                putExtra(EXTRA_FEELS_LIKE, weather.feelsLike)
                putExtra(EXTRA_HUMIDITY, weather.humidity)
                putExtra(EXTRA_PRESSURE, weather.pressure)
                putExtra(EXTRA_WIND_SPEED, weather.windSpeed)
                putExtra(EXTRA_TITLE, weather.title)
                putExtra(EXTRA_DESCRIPTION, weather.description)
                putExtra(EXTRA_ICON_URL, weather.iconUrl)
            }
        }
    }
}