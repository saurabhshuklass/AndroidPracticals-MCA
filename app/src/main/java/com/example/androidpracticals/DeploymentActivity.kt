package com.example.androidpracticals

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DeploymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_deployment)

        val textView = findViewById<TextView>(R.id.txtDeployment)

        val deploymentSteps = """
            PRACTICAL 4:
            Virtual & Physical Device Deployment

            Using USB Cable (Wired Method):
            Step 1: Enable Developer Options
            Step 2: Enable USB Debugging
            Step 3: Connect mobile using USB cable
            Step 4: Click Run in Android Studio
            Step 5: Select connected device

            Using Wireless Debugging:
            Step 1: Connect phone & laptop to same WiFi
            Step 2: Enable Wireless Debugging
            Step 3: Pair device
            Step 4: Click Run

            Created by Saurabh Shukla
        """.trimIndent()

        textView.text = deploymentSteps
    }
}