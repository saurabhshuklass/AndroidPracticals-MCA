package com.example.androidpracticals

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class VersionActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_version)

        val textView: TextView = findViewById(R.id.txtResult)

        val versionFeatures = mapOf(

            "Android 1" to "• Initial release\n• Basic UI\n• Web browser support",

            "Android 2" to "• Google Maps\n• Multi-touch support\n• Improved keyboard",

            "Android 3" to "• Tablet optimized UI\n• System bar\n• Action bar",

            "Android 4" to "• Holo theme\n• Face unlock\n• Improved notifications",

            "Android 5" to "• Material Design\n• ART runtime\n• Lock screen notifications",

            "Android 6" to "• Runtime permissions\n• Fingerprint support\n• Doze mode",

            "Android 7" to "• Multi-window mode\n• VR support\n• Direct reply notifications",

            "Android 8" to "• Picture-in-picture\n• Notification channels\n• Autofill framework",

            "Android 9" to "• Adaptive battery\n• Gesture navigation\n• Digital wellbeing",

            "Android 10" to "• Dark mode\n• Privacy controls\n• Smart reply",

            "Android 11" to "• Chat bubbles\n• Screen recording\n• One-time permissions",

            "Android 12" to "• Material You\n• Privacy dashboard\n• Mic & camera indicators",

            "Android 13" to "• Themed icons\n• Per-app language\n• Improved media controls",

            "Android 14" to "• Better battery optimization\n• Enhanced security\n• Predictive back gesture",

            "Android 15" to "• AI performance boost\n• Advanced privacy tools\n• Improved multitasking",

            "Android 16" to "• Smart AI assistant\n• Enhanced battery saver\n• Advanced system optimization"
        )

        findViewById<Button>(R.id.btn1).setOnClickListener {
            textView.text = versionFeatures["Android 1.0"] + "\n\nCreated by Saurabh Shukla"
        }

        findViewById<Button>(R.id.btn2).setOnClickListener {
            textView.text = versionFeatures["Android 2.0"] + "\n\nCreated by Saurabh Shukla"
        }

        findViewById<Button>(R.id.btn3).setOnClickListener {
            textView.text = versionFeatures["Android 3.0"] + "\n\nCreated by Saurabh Shukla"
        }

        findViewById<Button>(R.id.btn4).setOnClickListener {
            textView.text = versionFeatures["Android 4.0"] + "\n\nCreated by Saurabh Shukla"
        }

        findViewById<Button>(R.id.btn5).setOnClickListener {
            textView.text = versionFeatures["Android 5.0"] + "\n\nCreated by Saurabh Shukla"
        }

        findViewById<Button>(R.id.btn6).setOnClickListener {
            textView.text = versionFeatures["Android 6.0"] + "\n\nCreated by Saurabh Shukla"
        }

        findViewById<Button>(R.id.btn7).setOnClickListener {
            textView.text = versionFeatures["Android 7.0"] + "\n\nCreated by Saurabh Shukla"
        }

        findViewById<Button>(R.id.btn8).setOnClickListener {
            textView.text = versionFeatures["Android 8.0"] + "\n\nCreated by Saurabh Shukla"
        }

        findViewById<Button>(R.id.btn9).setOnClickListener {
            textView.text = versionFeatures["Android 9.0"] + "\n\nCreated by Saurabh Shukla"
        }

        findViewById<Button>(R.id.btn10).setOnClickListener {
            textView.text = versionFeatures["Android 10"] + "\n\nCreated by Saurabh Shukla"
        }

        findViewById<Button>(R.id.btn11).setOnClickListener {
            textView.text = versionFeatures["Android 11"] + "\n\nCreated by Saurabh Shukla"
        }

        findViewById<Button>(R.id.btn12).setOnClickListener {
            textView.text = versionFeatures["Android 12"] + "\n\nCreated by Saurabh Shukla"
        }

        findViewById<Button>(R.id.btn13).setOnClickListener {
            textView.text = versionFeatures["Android 13"] + "\n\nCreated by Saurabh Shukla"
        }

        findViewById<Button>(R.id.btn14).setOnClickListener {
            textView.text = versionFeatures["Android 14"] + "\n\nCreated by Saurabh Shukla"
        }

        findViewById<Button>(R.id.btn15).setOnClickListener {
            textView.text = versionFeatures["Android 15"] + "\n\nCreated by Saurabh Shukla"
        }

        findViewById<Button>(R.id.btn16).setOnClickListener {
            textView.text = versionFeatures["Android 16"] + "\n\nCreated by Saurabh Shukla"
        }
    }
}