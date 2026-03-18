package com.example.myproject

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myproject.R

class EditProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gocart_edit_profile)

        val etProfileUsername = findViewById<EditText>(R.id.etEditName)
        val etProfileEmail = findViewById<EditText>(R.id.etEditEmail)
        val btnSaveChanges = findViewById<Button>(R.id.btnSaveProfile)

        // Retrieve the passed data from the Intent
        val passedUsername = intent.getStringExtra("USER_NAME")
        val passedEmail = intent.getStringExtra("USER_EMAIL")

        // Populate the UI with the passed data
        etProfileUsername.setText(passedUsername)
        etProfileEmail.setText(passedEmail)

        btnSaveChanges.setOnClickListener {
            // Save logic would go here (e.g., updating a database or SharedPreferences)
            Toast.makeText(this, "Profile Updated Successfully!", Toast.LENGTH_SHORT).show()
        }
    }
}