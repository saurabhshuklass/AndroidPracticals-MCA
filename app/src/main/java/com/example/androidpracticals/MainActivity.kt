package com.example.androidpracticals

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btn1).setOnClickListener {
            startActivity(Intent(this, BasicAppActivity::class.java))
        }

        findViewById<Button>(R.id.btn2).setOnClickListener {
            startActivity(Intent(this, VersionActivity::class.java))
        }

        findViewById<Button>(R.id.btn3).setOnClickListener {
            startActivity(Intent(this, ComponentsActivity::class.java))
        }

        findViewById<Button>(R.id.btn4).setOnClickListener {
            startActivity(Intent(this, DeploymentActivity::class.java))
        }

        findViewById<Button>(R.id.btn5).setOnClickListener {
            startActivity(Intent(this, ResourcesActivity::class.java))
        }

        findViewById<Button>(R.id.btn6).setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        findViewById<Button>(R.id.btn7).setOnClickListener {
            startActivity(Intent(this, ToastDialogActivity::class.java))
        }

        findViewById<Button>(R.id.btn8).setOnClickListener {
            startActivity(Intent(this, FormActivity::class.java))
        }

        findViewById<Button>(R.id.btn9).setOnClickListener {
            startActivity(Intent(this, LayoutActivity::class.java))
        }

        findViewById<Button>(R.id.btn10).setOnClickListener {
            startActivity(Intent(this, CustomViewActivity::class.java))
        }
    }
}