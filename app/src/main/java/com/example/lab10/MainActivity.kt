package com.example.lab10

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var cityEditText: EditText
    private lateinit var searchButton: Button
    private lateinit var cityNameText: TextView
    private lateinit var weatherIconText: TextView
    private lateinit var temperatureText: TextView
    private lateinit var descriptionText: TextView
    private lateinit var humidityText: TextView
    private lateinit var feelsLikeText: TextView
    private lateinit var windText: TextView
    private lateinit var cloudText: TextView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupListeners()
    }

    private fun initViews() {
        cityEditText = findViewById(R.id.cityEditText)
        searchButton = findViewById(R.id.searchButton)
        cityNameText = findViewById(R.id.cityNameText)
        weatherIconText = findViewById(R.id.weatherIconText)
        temperatureText = findViewById(R.id.temperatureText)
        descriptionText = findViewById(R.id.descriptionText)
        humidityText = findViewById(R.id.humidityText)
        feelsLikeText = findViewById(R.id.feelsLikeText)
        windText = findViewById(R.id.windText)
        cloudText = findViewById(R.id.cloudText)
        progressBar = findViewById(R.id.progressBar)
    }

    private fun setupListeners() {
        searchButton.setOnClickListener {
            val city = cityEditText.text.toString().trim()
            if (city.isNotEmpty()) {
                fetchWeatherForCity(city)
            } else {
                Toast.makeText(this, "Введите название города", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun fetchWeatherForCity(cityName: String) {
        showLoading(true)

        lifecycleScope.launch {
            try {
                val geoResponse = RetrofitClient.geoApiService.searchCity(
                    name = cityName,
                    count = 1,
                    language = "ru"
                )

                if (geoResponse.isSuccessful && geoResponse.body() != null) {
                    val geocodingData = geoResponse.body()!!

                    if (geocodingData.results != null && geocodingData.results!!.isNotEmpty()) {
                        val location = geocodingData.results!![0]

                        val weatherResponse = RetrofitClient.weatherApiService.getWeather(
                            latitude = location.latitude,
                            longitude = location.longitude
                        )

                        if (weatherResponse.isSuccessful && weatherResponse.body() != null) {
                            val weatherData = weatherResponse.body()!!
                            // ИСПРАВЛЕНО: используем ?: "" для nullable country
                            displayWeatherData(location.name, location.country ?: "", weatherData)
                        } else {
                            showError("Не удалось получить данные о погоде")
                        }
                    } else {
                        showError("Город '$cityName' не найден")
                    }
                } else {
                    showError("Ошибка поиска: ${geoResponse.code()}")
                }
            } catch (e: Exception) {
                showError("Ошибка: ${e.message}")
                e.printStackTrace()
            } finally {
                showLoading(false)
            }
        }
    }

    private fun displayWeatherData(cityName: String, country: String, weather: WeatherData) {
        val current = weather.current

        cityNameText.text = if (country.isNotEmpty()) {
            "$cityName, $country"
        } else {
            cityName
        }

        weatherIconText.text = WeatherCodeUtils.getWeatherIcon(
            current.weatherCode,
            current.isDay == 1
        )

        temperatureText.text = String.format(Locale.getDefault(), "%d°C", current.temperature.toInt())
        descriptionText.text = WeatherCodeUtils.getWeatherDescription(current.weatherCode)

        humidityText.text = String.format(Locale.getDefault(), "%d%%", current.relativeHumidity2m)
        feelsLikeText.text = String.format(Locale.getDefault(), "%d°C", current.apparentTemperature.toInt())
        windText.text = String.format(Locale.getDefault(), "%d м/с", current.windSpeed10m.toInt())
        cloudText.text = String.format(Locale.getDefault(), "%d%%", current.cloudCover)
    }

    private fun showLoading(show: Boolean) {
        progressBar.visibility = if (show) View.VISIBLE else View.GONE
        searchButton.isEnabled = !show
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}