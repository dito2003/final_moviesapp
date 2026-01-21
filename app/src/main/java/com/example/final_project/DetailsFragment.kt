package com.example.final_project

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import coil.load
import com.example.final_project.databinding.FragmentDetailsBinding

class DetailsFragment : Fragment(R.layout.fragment_details) {

    private var _binding: FragmentDetailsBinding? = null
    private val binding get() = _binding!!

    private val args: DetailsFragmentArgs by navArgs()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentDetailsBinding.bind(view)

        binding.movieTitle.text = args.movieTitle
        binding.moviePoster.load(args.moviePosterUrl)
        binding.moviePlot.text = args.moviePlot
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
