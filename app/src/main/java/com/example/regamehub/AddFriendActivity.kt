package com.example.regamehub

import FriendModel
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.textfield.TextInputEditText

class AddFriendActivity : AppCompatActivity() {

    private lateinit var etSearch: TextInputEditText
    private lateinit var rvPotential: RecyclerView
    private lateinit var rvMyFriends: RecyclerView

    private val potentialFriends = listOf(
        FriendModel("Budi Gaming", "Online"),
        FriendModel("Siti ProPlayer", "Offline"),
        FriendModel("Andi Noob", "Online"),
        FriendModel("Rina Carry", "Online"),
        FriendModel("Doni ML", "Busy"),
        FriendModel("Eko Streamer", "Online"),
        FriendModel("Laras Gamer", "Offline")
    )

    private val myFriends = listOf(
        FriendModel("Fajar", "Online", true),
        FriendModel("Dewi", "Offline", true),
        FriendModel("Rudi", "Online", true),
        FriendModel("Tina", "Busy", true)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_friend)

        etSearch = findViewById(R.id.etSearchFriend)
        rvPotential = findViewById(R.id.rvPotentialFriends)
        rvMyFriends = findViewById(R.id.rvMyFriends)

        // Potential Friends (bisa search & add dummy)
        rvPotential.layoutManager = LinearLayoutManager(this)
        val potentialAdapter = FriendAdapter(potentialFriends) { friend ->
            Toast.makeText(this, "Menambahkan ${friend.name} sebagai teman!", Toast.LENGTH_SHORT).show()
        }
        rvPotential.adapter = potentialAdapter

        // My Friends (statis, nggak bisa klik)
        rvMyFriends.layoutManager = LinearLayoutManager(this)
        rvMyFriends.adapter = FriendAdapter(myFriends) {}  // no click

        // Search filter real-time
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().trim().lowercase()
                val filtered = if (query.isEmpty()) potentialFriends else potentialFriends.filter {
                    it.name.lowercase().contains(query)
                }
                (rvPotential.adapter as FriendAdapter).updateData(filtered)
            }
        })

        // Bottom Navigation
        val bottomNavigation: BottomNavigationView = findViewById(R.id.bottom_navigation_add)
        bottomNavigation.selectedItemId = R.id.nav_add

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, DashboardActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_add -> true  // Sudah di sini
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}