package com.hallisanthe.digital

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val logoutButton = findViewById<Button>(R.id.logoutButton)

        logoutButton.setOnClickListener {

            // Firebase Logout
            FirebaseAuth.getInstance().signOut()

            // Go to Login Page
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)

            // Close current activity
            finish()
        }
    }
}