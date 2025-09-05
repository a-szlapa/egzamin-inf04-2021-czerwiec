package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val emailName = findViewById<EditText>(R.id.emailInput)
        val passwordName = findViewById<EditText>(R.id.passwordInput)
        val repeatPasswordName = findViewById<EditText>(R.id.repeatPasswordInput)
        val replay = findViewById<TextView>(R.id.replayTextView)
        val registerButton = findViewById<Button>(R.id.registerButton)

        registerButton.setOnClickListener {
            val email = emailName.text.toString()
            val password = passwordName.text.toString()
            val repeatedPassword = repeatPasswordName.text.toString()

            if (!email.contains("@")) {
                replay.text = "Nieprawidłowy adres e-mail"
            } else if (password != repeatedPassword) {
                replay.text = "Hasła się różnią"
            } else {
                replay.text = "Witaj $email"
            }

        }




    }
}