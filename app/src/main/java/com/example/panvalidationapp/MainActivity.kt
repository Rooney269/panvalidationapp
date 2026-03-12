package com.example.panvalidationapp

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val panEditText = findViewById<EditText>(R.id.etPan)
        val pinEditText = findViewById<EditText>(R.id.etPincode)
        val validateBtn = findViewById<Button>(R.id.btnValidate)

        validateBtn.setOnClickListener {

            val pan = panEditText.text.toString().trim()
            val pincode = pinEditText.text.toString().trim()

            val panPattern = Regex("[A-Z0-9]{10}")
            val pinPattern = Regex("\\d{6}")

            // i) Check empty fields
            if (pan.isEmpty() || pincode.isEmpty()) {
                Toast.makeText(this, "Fields should not be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ii) PAN validation
            if (!panPattern.matches(pan)) {
                panEditText.error = "PAN must be 10 alphanumeric characters"
                return@setOnClickListener
            }

            // iii) Pincode validation
            if (!pinPattern.matches(pincode)) {
                pinEditText.error = "Pincode must be 6 digits"
                return@setOnClickListener
            }

            Toast.makeText(this, "Validation Successful", Toast.LENGTH_SHORT).show()
        }
    }
}