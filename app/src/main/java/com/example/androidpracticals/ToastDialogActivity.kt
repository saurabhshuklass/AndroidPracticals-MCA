package com.example.androidpracticals

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class ToastDialogActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_toast_dialog)

        val btnToast = findViewById<Button>(R.id.btnToast)
        btnToast.setOnClickListener {
            Toast.makeText(
                this,
                "This is a Toast Message\nCreated by Saurabh Shukla",
                Toast.LENGTH_SHORT
            ).show()
        }

        val btnSimple = findViewById<Button>(R.id.btnSimpleDialog)
        btnSimple.setOnClickListener {
            val dialog = AlertDialog.Builder(this)
            dialog.setTitle("Simple Dialog")
            dialog.setMessage("This is a simple dialog.\nCreated by Saurabh Shukla")
            dialog.setPositiveButton("OK", null)
            dialog.show()
        }

        val btnPositive = findViewById<Button>(R.id.btnPositiveDialog)
        btnPositive.setOnClickListener {
            val dialog = AlertDialog.Builder(this)
            dialog.setTitle("Confirmation")
            dialog.setMessage("Do you want to continue?")
            dialog.setPositiveButton("Yes") { _, _ ->
                Toast.makeText(this, "You clicked Yes", Toast.LENGTH_SHORT).show()
            }
            dialog.show()
        }

        val btnNegative = findViewById<Button>(R.id.btnNegativeDialog)
        btnNegative.setOnClickListener {
            val dialog = AlertDialog.Builder(this)
            dialog.setTitle("Delete Item")
            dialog.setMessage("Are you sure you want to delete?")
            dialog.setNegativeButton("No") { _, _ ->
                Toast.makeText(this, "Deletion Cancelled", Toast.LENGTH_SHORT).show()
            }
            dialog.show()
        }

        val btnNeutral = findViewById<Button>(R.id.btnNeutralDialog)
        btnNeutral.setOnClickListener {
            val dialog = AlertDialog.Builder(this)
            dialog.setTitle("Reminder")
            dialog.setMessage("Do you want to save changes?")
            dialog.setNeutralButton("Later") { _, _ ->
                Toast.makeText(this, "Saved for later", Toast.LENGTH_SHORT).show()
            }
            dialog.show()
        }

        val btnAllDialog = findViewById<Button>(R.id.btnAllDialog)
        btnAllDialog.setOnClickListener {

            val dialog = AlertDialog.Builder(this)

            dialog.setTitle("Complete Dialog Example")
            dialog.setMessage("Choose any option below\nCreated by Saurabh Shukla")

            dialog.setPositiveButton("Yes") { _, _ ->
                Toast.makeText(this, "You clicked YES", Toast.LENGTH_SHORT).show()
            }

            dialog.setNegativeButton("No") { _, _ ->
                Toast.makeText(this, "You clicked NO", Toast.LENGTH_SHORT).show()
            }

            dialog.setNeutralButton("Maybe") { _, _ ->
                Toast.makeText(this, "You clicked MAYBE", Toast.LENGTH_SHORT).show()
            }

            dialog.show()
        }
    }
}