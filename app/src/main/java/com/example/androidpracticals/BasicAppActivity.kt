package com.example.androidpracticals

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class BasicAppActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_basic_app)
    }
}