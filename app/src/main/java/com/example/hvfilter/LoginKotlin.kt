package com.example.hvfilter

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hvfilter.model.isLoginValid
import com.google.android.material.snackbar.Snackbar

class LoginKotlin : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.login_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val button = findViewById<Button>(R.id.backToHomeButton)

        button.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        val userInput = findViewById<EditText>(R.id.userInsert)
        val passwordInput = findViewById<EditText>(R.id.passwordInsert)
        val sendButton = findViewById<Button>(R.id.sendDataButton)

        sendButton.setOnClickListener {
            val user = userInput.text.toString()
            val password = passwordInput.text.toString()

            if(!isLoginValid(user, password)){
                Snackbar.make(findViewById(R.id.main), "Usuário ou senha inválidos", Snackbar.LENGTH_SHORT).show()
            } else {
                Snackbar.make(findViewById(R.id.main), "Perfeito, bem vindo ${user}", Snackbar.LENGTH_SHORT).show()
                val intent = Intent(this, DefaultAppPageEletrician::class.java)
                startActivity(intent)
            }


        }


    }
}