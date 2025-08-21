// MainActivity.kt
package com.example.getjokefrominternet;

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private lateinit var textViewSetup: TextView
    private lateinit var textViewPunchline: TextView
    private lateinit var buttonJoke: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Bind views
        textViewSetup = findViewById(R.id.textViewSetup)
        textViewPunchline = findViewById(R.id.textViewPunchline)
        buttonJoke = findViewById(R.id.buttonJoke)

        // Setup Retrofit
        val retrofit = Retrofit.Builder()
            .baseUrl("https://official-joke-api.appspot.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service = retrofit.create(JokeApi::class.java)

        // Button click
        buttonJoke.setOnClickListener {
            buttonJoke.text = "Loading..."

            val call = service.getRandomJoke()
            call.enqueue(object : Callback<Joke> {
                override fun onResponse(call: Call<Joke>, response: Response<Joke>) {
                    if (response.isSuccessful) {
                        val joke = response.body()
                        joke?.let {
                            textViewSetup.text = it.setup
                            textViewPunchline.text = it.punchline
                            textViewPunchline.visibility = android.view.View.VISIBLE
                        }
                    } else {
                        showError("No joke found")
                    }
                    buttonJoke.text = "Next Joke"
                }

                override fun onFailure(call: Call<Joke>, t: Throwable) {
                    showError("Error: ${t.message}")
                    buttonJoke.text = "Get Joke"
                }
            })
        }
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}