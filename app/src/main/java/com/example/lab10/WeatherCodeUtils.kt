package com.example.lab10

object WeatherCodeUtils {

    fun getWeatherDescription(code: Int): String {
        return when (code) {
            0 -> "Ясно"
            1, 2, 3 -> "Переменная облачность"
            45, 48 -> "Туман"
            51, 53, 55 -> "Морось"
            61, 63, 65 -> "Дождь"
            71, 73, 75 -> "Снег"
            80, 81, 82 -> "Ливень"
            95 -> "Гроза"
            96, 99 -> "Гроза с градом"
            else -> "Неизвестно"
        }
    }

    fun getWeatherIcon(code: Int, isDay: Boolean): String {
        return when {
            code == 0 -> if (isDay) "☀️" else "🌙"
            code in 1..3 -> if (isDay) "⛅" else "🌥️"
            code in 45..48 -> "🌫️"
            code in 51..55 -> "🌦️"
            code in 61..67 -> "🌧️"
            code in 71..77 -> "🌨️"
            code in 80..82 -> "⛈️"
            code in 95..99 -> "⚡"
            else -> "❓"
        }
    }
}