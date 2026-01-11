package com.example.regamehub

import FriendModel
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class FriendAdapter(
    private var friends: List<FriendModel>,
    private val onAddClick: (FriendModel) -> Unit  // callback kalau ditekan Add
) : RecyclerView.Adapter<FriendAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivAvatar: ImageView = itemView.findViewById(R.id.ivFriendAvatar)
        val tvName: TextView = itemView.findViewById(R.id.tvFriendName)
        val tvStatus: TextView = itemView.findViewById(R.id.tvFriendStatus)
        val btnAdd: Button = itemView.findViewById(R.id.btnAddFriend)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_friend, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val friend = friends[position]
        holder.tvName.text = friend.name
        holder.tvStatus.text = friend.status

        if (friend.isFriend) {
            holder.btnAdd.text = "Sudah Teman"
            holder.btnAdd.isEnabled = false
            holder.btnAdd.backgroundTintList = android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#444654"))
        } else {
            holder.btnAdd.setOnClickListener {
                onAddClick(friend)
                Toast.makeText(holder.itemView.context, "Menambahkan ${friend.name}", Toast.LENGTH_SHORT).show()
            }
        }
    }
    fun updateData(newList: List<FriendModel>) {
        friends = newList
        notifyDataSetChanged()
    }
    override fun getItemCount(): Int = friends.size
}