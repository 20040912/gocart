package com.example.myproject

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvSignup = findViewById<TextView>(R.id.tvSignup)
        val tvForgotPassword = findViewById<TextView>(R.id.tvForgotPassword)

        // 1. Pass Data to Profile Screen on Login
        btnLogin.setOnClickListener {
            val email = etEmail.text.toString()

            val intent = Intent(this, EditProfileActivity::class.java)
            intent.putExtra("USER_EMAIL", email)
            intent.putExtra("USER_NAME", "User") // Default name if coming from login
            startActivity(intent)
            finish() // Close login screen
        }

        // 2. Navigate to Signup (Register)
        tvSignup.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }

        // 3. Navigate to Forgot Password
        tvForgotPassword.setOnClickListener {
            startActivity(Intent(this, ChangePasswordActivity::class.java))
        }
    }
}