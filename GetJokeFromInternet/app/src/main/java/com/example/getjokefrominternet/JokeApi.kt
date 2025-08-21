package com.example.getjokefrominternet

import retrofit2.Call
import retrofit2.http.GET;

interface JokeApi {
    @GET("random_joke")
    fun getRandomJoke(): Call<Joke>
}
