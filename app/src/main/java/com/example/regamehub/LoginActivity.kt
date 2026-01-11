package com.example.regamehub

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnLogin: Button = findViewById(R.id.btnLogin)
        val tvRegister: TextView = findViewById(R.id.tvRegister)
        val etUsername: TextInputEditText = findViewById(R.id.etUsername)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()

            if (username.isNotEmpty()) {

                // SIMPAN USER KE PREFS (INI KUNCINYA)
                Prefs.saveUser(
                    this,
                    username,
                    "$username@email.com"
                )

                startActivity(Intent(this, DashboardActivity::class.java))
                finish()

            } else {
                etUsername.error = "Please enter your username"
            }
        }

        tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}
