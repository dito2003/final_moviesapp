package com.example.final_project.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface MovieApiService {

    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Query("api_key") apiKey: String = "YOUR_API_KEY" // Replace with your TMDb API key
    ): MovieResponse
}
