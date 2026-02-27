package com.example.androidpracticals

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class FormActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        val name = findViewById<EditText>(R.id.etName)
        val email = findViewById<EditText>(R.id.etEmail)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroupGender)
        val cbJava = findViewById<CheckBox>(R.id.cbJava)
        val cbKotlin = findViewById<CheckBox>(R.id.cbKotlin)
        val submit = findViewById<Button>(R.id.btnSubmit)

        submit.setOnClickListener {

            val userName = name.text.toString()
            val userEmail = email.text.toString()

            val selectedGenderId = radioGroup.checkedRadioButtonId
            val gender = if (selectedGenderId != -1) {
                findViewById<RadioButton>(selectedGenderId).text.toString()
            } else {
                "Not Selected"
            }

            val skills = mutableListOf<String>()
            if (cbJava.isChecked) skills.add("Java")
            if (cbKotlin.isChecked) skills.add("Kotlin")

            val skillText = if (skills.isNotEmpty()) skills.joinToString() else "None"

            Toast.makeText(
                this,
                """
                Name: $userName
                Email: $userEmail
                Gender: $gender
                Skills: $skillText
                
                Registered Successfully!
                Created by Saurabh Shukla
                """.trimIndent(),
                Toast.LENGTH_LONG
            ).show()
        }
    }
}