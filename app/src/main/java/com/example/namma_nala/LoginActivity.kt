package com.example.namma_nala

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val tilEmail = findViewById<TextInputLayout>(R.id.tilEmail)
        val tilPassword = findViewById<TextInputLayout>(R.id.tilPassword)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvSignUp = findViewById<TextView>(R.id.tvSignUp)
        val tvForgotPassword = findViewById<TextView>(R.id.tvForgotPassword)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            // Clear previous errors
            tilEmail.error = null
            tilPassword.error = null

            var hasError = false

            if (email.isEmpty()) {
                tilEmail.error = "Email or mobile number is required"
                hasError = true
            } else if (!email.contains("@") && email.length < 10) {
                tilEmail.error = "Enter a valid email or 10-digit mobile"
                hasError = true
            }

            if (password.isEmpty()) {
                tilPassword.error = "Password is required"
                hasError = true
            } else if (password.length < 6) {
                tilPassword.error = "Password must be at least 6 characters"
                hasError = true
            }

            if (!hasError) {
                // Demo login — any valid-looking credentials succeed
                navigateToDashboard()
            }
        }

        tvSignUp.setOnClickListener {
            Toast.makeText(this, "Farmer registration coming soon!", Toast.LENGTH_SHORT).show()
        }

        tvForgotPassword.setOnClickListener {
            Toast.makeText(this, "Password reset link will be sent to your email.", Toast.LENGTH_SHORT).show()
        }
    }

    private fun navigateToDashboard() {
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
