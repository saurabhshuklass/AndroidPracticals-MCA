package com.example.androidpracticals

import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CustomViewActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_custom_view)

        val button = findViewById<Button>(R.id.btnCustom)
        val toggle = findViewById<Switch>(R.id.switchToggle)
        val image = findViewById<ImageView>(R.id.imgView)

        // Button Click
        button.setOnClickListener {
            button.text = "Clicked!"
            button.setBackgroundColor(Color.GREEN)

            Toast.makeText(
                this,
                "Custom Button Clicked\nSaurabh Shukla",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Toggle Switch
        toggle.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                image.setImageResource(R.drawable.ic_launcher_foreground)
                Toast.makeText(this, "Toggle ON", Toast.LENGTH_SHORT).show()
            } else {
                image.setImageResource(R.mipmap.ic_launcher)
                Toast.makeText(this, "Toggle OFF", Toast.LENGTH_SHORT).show()
            }
        }
    }
}