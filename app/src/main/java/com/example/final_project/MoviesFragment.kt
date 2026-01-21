package com.example.final_project

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.final_project.data.Movie
import com.example.final_project.databinding.FragmentMoviesBinding

class MoviesFragment : Fragment() {

    private var _binding: FragmentMoviesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMoviesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val movies = listOf(
            Movie(
                "The Pursuit of Happyness",
                "Drama",
                2006,
                "https://m.media-amazon.com/images/I/51i+GQEvK1L._AC_.jpg"
            ),
            Movie(
                "Parasite",
                "Drama",
                2019,
                "https://m.media-amazon.com/images/I/91sOou+3wEL._SL1500_.jpg"
            ),
            Movie(
                "Superbad",
                "Comedy",
                2007,
                "https://m.media-amazon.com/images/I/51v5ZpFyaFL._AC_.jpg"
            ),
            Movie(
                "Inception",
                "Sci-Fi",
                2010,
                "https://m.media-amazon.com/images/I/51v5ZpFyaFL._AC_.jpg"
            ),
            Movie(
                "Spider-Man: Into the Spider-Verse",
                "Animation",
                2018,
                "https://m.media-amazon.com/images/I/91Nfj5V5zqL._AC_SL1500_.jpg"
            )
        )

        val adapter = MovieAdapter(movies)
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
