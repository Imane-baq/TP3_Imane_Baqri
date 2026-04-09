package com.example.tp3_imane_baqri

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.tp3_imane_baqri.data.WeatherRepository
import com.example.tp3_imane_baqri.databinding.ActivityWeatherBinding
import com.example.tp3_imane_baqri.model.WeatherUiModel
import com.example.tp3_imane_baqri.network.WeatherApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WeatherActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWeatherBinding
    private val repository by lazy { WeatherRepository(WeatherApiService.create()) }
    private var currentWeather: WeatherUiModel? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeatherBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRefresh.setOnClickListener { loadWeather() }
        binding.btnRetry.setOnClickListener { loadWeather() }

        binding.btnShowDetails.setOnClickListener {
            currentWeather?.let { weather ->
                startActivity(DetailActivity.newIntent(this, weather))
            }
        }

        binding.btnBackHome.setOnClickListener {
            finish()
        }

        loadWeather()
    }
    private fun loadWeather() {
        val apiKey = BuildConfig.OPENWEATHER_API_KEY

        if (apiKey.isBlank()) {
            showError(getString(R.string.error_missing_api_key))
            return
        }

        showLoading()

        lifecycleScope.launch {
            try {
                val weather = withContext(Dispatchers.IO) {
                    repository.fetchWeatherForQuebec(apiKey)
                }

                if (weather == null) {
                    showNoData()
                } else {
                    currentWeather = weather
                    showWeather(weather)
                }
            } catch (exception: Exception) {
                showError(
                    getString(
                        R.string.error_loading_weather,
                        exception.localizedMessage ?: getString(R.string.unknown_error)
                    )
                )
            }
        }
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.layoutWeatherContent.visibility = View.GONE
        binding.tvStateMessage.visibility = View.GONE
        binding.btnRetry.visibility = View.GONE
    }

    private fun showWeather(weather: WeatherUiModel) {
        binding.progressBar.visibility = View.GONE
        binding.layoutWeatherContent.visibility = View.VISIBLE
        binding.tvStateMessage.visibility = View.GONE
        binding.btnRetry.visibility = View.GONE

        binding.tvCity.text = weather.city
        binding.tvTemperature.text = getString(R.string.temperature_format, weather.temperature)
        binding.tvWeatherTitle.text = weather.title
        binding.tvWeatherDescription.text = weather.description

        Glide.with(this)
            .load(weather.iconUrl)
            .into(binding.ivWeatherIcon)
    }

    private fun showError(message: String) {
        binding.progressBar.visibility = View.GONE
        binding.layoutWeatherContent.visibility = View.GONE
        binding.tvStateMessage.visibility = View.VISIBLE
        binding.btnRetry.visibility = View.VISIBLE
        binding.tvStateMessage.text = message
    }

    private fun showNoData() {
        binding.progressBar.visibility = View.GONE
        binding.layoutWeatherContent.visibility = View.GONE
        binding.tvStateMessage.visibility = View.VISIBLE
        binding.btnRetry.visibility = View.VISIBLE
        binding.tvStateMessage.text = getString(R.string.no_data)
    }
}