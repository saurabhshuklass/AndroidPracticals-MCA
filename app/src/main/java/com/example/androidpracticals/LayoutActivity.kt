package com.example.androidpracticals

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class LayoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_layout)

        val btnLinear = findViewById<Button>(R.id.btnLinear)
        val btnConstraint = findViewById<Button>(R.id.btnConstraint)

        btnLinear.setOnClickListener {
            openLinearLayout()
        }

        btnConstraint.setOnClickListener {
            openConstraintLayout()
        }
    }

    private fun openLinearLayout() {

        setContentView(R.layout.activity_layout_linear)

        val num1 = findViewById<android.widget.EditText>(R.id.etNum1)
        val num2 = findViewById<android.widget.EditText>(R.id.etNum2)
        val button = findViewById<android.widget.Button>(R.id.btnAdd)
        val result = findViewById<android.widget.TextView>(R.id.txtResult)

        button.setOnClickListener {
            val n1 = num1.text.toString().toIntOrNull() ?: 0
            val n2 = num2.text.toString().toIntOrNull() ?: 0
            result.text = "Result: ${n1 + n2}"
        }
    }

    private fun openConstraintLayout() {

        setContentView(R.layout.activity_layout_constraint)

        val num1 = findViewById<android.widget.EditText>(R.id.etCNum1)
        val num2 = findViewById<android.widget.EditText>(R.id.etCNum2)
        val button = findViewById<android.widget.Button>(R.id.btnCAdd)
        val result = findViewById<android.widget.TextView>(R.id.txtCResult)

        button.setOnClickListener {
            val n1 = num1.text.toString().toIntOrNull() ?: 0
            val n2 = num2.text.toString().toIntOrNull() ?: 0
            result.text = "Result: ${n1 + n2}"
        }
    }
}