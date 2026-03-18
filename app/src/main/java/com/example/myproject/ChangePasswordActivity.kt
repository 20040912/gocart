package com.example.myproject

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ChangePasswordActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gocart_change_password)

        val etCurrentPass = findViewById<EditText>(R.id.etCurrentPass)
        val etNewPass = findViewById<EditText>(R.id.etNewPass)
        val etConfirmNewPass = findViewById<EditText>(R.id.etConfirmNewPass)
        val btnUpdateSecurity = findViewById<Button>(R.id.btnUpdateSecurity)

        btnUpdateSecurity.setOnClickListener {
            val currentPass = etCurrentPass.text.toString()
            val newPass = etNewPass.text.toString()
            val confirmPass = etConfirmNewPass.text.toString()

            // 🔍 Validation
            if (currentPass.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (newPass.length < 6) {
                Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (newPass != confirmPass) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ✅ Simulated password update (replace with real logic)
            Toast.makeText(this, "Password updated successfully!", Toast.LENGTH_SHORT).show()

            // Optional: Close activity after update
            finish()
        }
    }
}