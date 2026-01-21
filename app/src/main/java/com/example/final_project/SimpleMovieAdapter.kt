package com.example.final_project

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.final_project.data.local.Movie

class SimpleMovieAdapter : ListAdapter<Movie, SimpleMovieAdapter.SimpleMovieViewHolder>(MovieDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SimpleMovieViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_movie_simple, parent, false)
        return SimpleMovieViewHolder(view)
    }

    override fun onBindViewHolder(holder: SimpleMovieViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class SimpleMovieViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title: TextView = itemView.findViewById(R.id.movie_title)
        fun bind(movie: Movie) {
            title.text = movie.title
        }
    }

    private class MovieDiffCallback : DiffUtil.ItemCallback<Movie>() {
        override fun areItemsTheSame(oldItem: Movie, newItem: Movie): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Movie, newItem: Movie): Boolean {
            return oldItem == newItem
        }
    }
}
