package com.example.regamehub

import Comment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CommentAdapter(private val comments: List<Comment>) :
    RecyclerView.Adapter<CommentAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvUsername: TextView = itemView.findViewById(R.id.tvUsername)
        val tvText: TextView = itemView.findViewById(R.id.tvCommentText)
        val tvRating: TextView = itemView.findViewById(R.id.tvCommentRating)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_comment, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val comment = comments[position]
        holder.tvUsername.text = comment.username
        holder.tvText.text = comment.text
        holder.tvRating.text = "⭐".repeat(comment.rating.toInt())
    }

    override fun getItemCount(): Int = comments.size
}