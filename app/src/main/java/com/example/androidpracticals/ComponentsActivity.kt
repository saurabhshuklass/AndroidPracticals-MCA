package com.example.androidpracticals

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ComponentsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_components)

        findViewById<Button>(R.id.btnActivity).setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("name", "Saurabh Shukla")
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnStartService).setOnClickListener {
            startService(Intent(this, MyService::class.java))
        }

        findViewById<Button>(R.id.btnStopService).setOnClickListener {
            stopService(Intent(this, MyService::class.java))
        }

        findViewById<Button>(R.id.btnBroadcast).setOnClickListener {
            val intent = Intent("MY_CUSTOM_ACTION").setClassName(/* TODO: provide the application ID. For example: */
                packageName,
                "com.example.androidpracticals.MyReceiver"
            )
            sendBroadcast(intent)
        }
    }
}