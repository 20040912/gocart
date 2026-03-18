package com.example.myproject

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class SignupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gocart_register)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val btnSignup = findViewById<Button>(R.id.btnSignup)

        // Pass Data to Profile Screen on Successful Registration
        btnSignup.setOnClickListener {
            val username = etUsername.text.toString()
            val email = etEmail.text.toString()

            val intent = Intent(this, EditProfileActivity::class.java)
            // Attach the data payload
            intent.putExtra("USER_NAME", username)
            intent.putExtra("USER_EMAIL", email)
            startActivity(intent)
            finish()
        }
    }
}