package com.example.final_project

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import com.example.final_project.data.local.AppDatabase
import com.example.final_project.data.local.Movie

class MovieViewModel(application: Application) : AndroidViewModel(application) {

    private val movieDao = AppDatabase.getDatabase(application).movieDao()

    val allMovies: LiveData<List<Movie>> = movieDao.getAllMovies().asLiveData()
}
