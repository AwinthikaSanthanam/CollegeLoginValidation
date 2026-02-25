package com.example.collegeloginvalidation

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var etEmail: EditText
    lateinit var etPassword: EditText
    lateinit var btnValidate: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnValidate = findViewById(R.id.btnValidate)

        btnValidate.setOnClickListener {
            validateFields()
        }
    }

    private fun validateFields() {

        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        // i) Empty check
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Fields cannot be empty", Toast.LENGTH_SHORT).show()
            return
        }

        // ii) College Email Validation (example: must end with @college.edu)
        if (!email.matches(Regex("^[A-Za-z0-9._%+-]+@college\\.edu$"))) {
            etEmail.error = "Enter valid college email (example@college.edu)"
            return
        }

        // iii) Password validation
        // Minimum 12 characters
        // At least 1 uppercase
        // At least 1 number
        // At least 1 special symbol

        val passwordRegex = Regex("^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{12,}$")

        if (!password.matches(passwordRegex)) {
            etPassword.error = "Password must be 12+ chars, include 1 uppercase, 1 number & 1 special symbol"
            return
        }

        Toast.makeText(this, "Validation Successful", Toast.LENGTH_SHORT).show()
    }
}