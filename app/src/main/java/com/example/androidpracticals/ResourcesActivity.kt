package com.example.androidpracticals

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class ResourcesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resources)

        val button = findViewById<Button>(R.id.btnShowResources)

        val textView = findViewById<TextView>(R.id.txt2Resource)

        button.setOnClickListener {

            val count = resources.getInteger(R.integer.default_count)
            val numbers = resources.getIntArray(R.array.numbers_array)
            val appName = getString(R.string.resource_app_name)
            val days = resources.getStringArray(R.array.days_of_week)
            val primaryColor = ContextCompat.getColor(this, R.color.primaryColor)
            val textSize = resources.getDimension(R.dimen.text_size)
            val isBool = resources.getBoolean(R.bool.is_feature_enabled)

            // Display all values in txt2Resource
            textView.text = """
                App Name: $appName
                Integer Value: $count
                Integer Array: ${numbers.joinToString()}
                String Array: ${days.joinToString()}
                Boolean Value: $isBool
                """.trimIndent()

            // Apply dynamic changes
            textView.setTextColor(primaryColor)
            textView.textSize = textSize
        }
    }
}