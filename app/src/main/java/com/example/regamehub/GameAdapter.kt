package com.example.regamehub

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class GameAdapter(
    private val context: Context,
    private var games: List<GameModel>  // var biar bisa di-update
) : RecyclerView.Adapter<GameAdapter.GameViewHolder>() {

    inner class GameViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgGame: ImageView = itemView.findViewById(R.id.ivGameCover)
        val tvTitle: TextView  = itemView.findViewById(R.id.tvTitle)
        val tvGenre: TextView  = itemView.findViewById(R.id.tvGenre)
        val tvRating: TextView = itemView.findViewById(R.id.tvRating)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_game, parent, false)
        return GameViewHolder(view)
    }

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        val game = games[position]

        holder.imgGame.setImageResource(game.imageRes)
        holder.tvTitle.text = game.title
        holder.tvGenre.text = game.genre
        holder.tvRating.text = game.rating

        // Klik item → ke Detail
        holder.itemView.setOnClickListener {
            val intent = Intent(context, DetailGameActivity::class.java).apply {
                putExtra("GAME_TITLE", game.title)
                putExtra("GAME_GENRE", game.genre)
                putExtra("GAME_RATING_TEXT", game.rating)  // teks emoji
                putExtra("GAME_IMAGE", game.imageRes)
                putExtra("GAME_DESCRIPTION", game.description)
                // Kalau ada averageRating, tambah: putExtra("GAME_AVERAGE_RATING", game.averageRating)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = games.size

    // Fungsi update untuk search filter (ini yang bikin bisa refresh list)
    fun updateData(newList: List<GameModel>) {
        games = newList
        notifyDataSetChanged()  // refresh RecyclerView
    }
}