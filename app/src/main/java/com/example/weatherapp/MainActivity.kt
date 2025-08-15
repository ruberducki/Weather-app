package com.example.weatherapp

import android.os.AsyncTask
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONObject
import java.net.URL

class MainActivity : AppCompatActivity() {

    val CITY: String = "london,gb"
    val API: String = "API KEY HERE"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        weatherTask().execute()

    }

    inner class weatherTask() : AsyncTask<String, Void, String>() {
        override fun onPreExecute() {
            super.onPreExecute()
            findViewById<TextView>(R.id.error).visibility = View.INVISIBLE
        }

        override fun doInBackground(vararg params: String?): String? {
            var response:String?
            try{
                response = URL("https://api.openweathermap.org/data/2.5/weather?q=$CITY&units=metric&appid=$API").readText(
                    Charsets.UTF_8
                )
            }catch (e: Exception){
                response = null
            }
            return response
        }

        override fun onPostExecute(result: String?) {
            super.onPostExecute(result)
            try {
                val jsonObj = JSONObject(result)
                val main = jsonObj.getJSONObject("main")
                val wind = jsonObj.getJSONObject("wind")
                val weather = jsonObj.getJSONArray("weather").getJSONObject(0)

                val temp = Math.round(main.getDouble("temp")).toString()+"°C"
                val humidity = main.getString("humidity")
                val windSpeed = wind.getString("speed")
                val weatherDescription = weather.getString("description")
                val pressure = main.getString("pressure")
                val feelslike = Math.round(main.getDouble("feels_like")).toString() + "°C"
                val max = Math.round(main.getDouble("temp_max")).toString() + "°C"
                val min = Math.round(main.getDouble("temp_min")).toString() + "°C"

                findViewById<TextView>(R.id.temp).text = temp
                findViewById<TextView>(R.id.weather).text = weatherDescription.capitalize()
                findViewById<TextView>(R.id.humidity).text = "Humidity: $humidity%"
                findViewById<TextView>(R.id.wind).text = "Wind: $windSpeed m/s"
                findViewById<TextView>(R.id.temprange).text = "$min - $max"
                findViewById<TextView>(R.id.pressure).text = "Pressure: $pressure hPa"
                findViewById<TextView>(R.id.feelslike).text = "Feels like $feelslike "


                findViewById<TextView>(R.id.error).visibility = View.INVISIBLE

            } catch (e: Exception) {
                findViewById<TextView>(R.id.error).visibility = View.VISIBLE
            }

        }
    }
}