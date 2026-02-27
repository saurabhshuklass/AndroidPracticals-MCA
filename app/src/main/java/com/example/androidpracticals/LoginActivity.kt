package com.example.androidpracticals

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val title = findViewById<TextView>(R.id.txtTitle)
        val username = findViewById<EditText>(R.id.etUsername)
        val password = findViewById<EditText>(R.id.etPassword)
        val loginButton = findViewById<Button>(R.id.btnLogin)

        // 🔹 Programmatically Modify UI
        title.setTextColor(Color.BLUE)
        loginButton.setBackgroundColor(Color.parseColor("#6200EE"))

        loginButton.setOnClickListener {

            val user = username.text.toString()
            val pass = password.text.toString()

            if (user == "admin" && pass == "1234") {

                title.text = "Login Successful"
                title.setTextColor(Color.GREEN)

                Toast.makeText(
                    this,
                    "Welcome $user\nCreated by Saurabh Shukla",
                    Toast.LENGTH_LONG
                ).show()

            } else {

                title.text = "Login Failed"
                title.setTextColor(Color.RED)

                Toast.makeText(
                    this,
                    "Invalid Credentials",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}