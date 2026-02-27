package com.example.androidpracticals

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class MyReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == "MY_CUSTOM_ACTION") {
            Toast.makeText(context,
                "Broadcast Received - Saurabh Shukla",
                Toast.LENGTH_SHORT).show()
        }
    }
}