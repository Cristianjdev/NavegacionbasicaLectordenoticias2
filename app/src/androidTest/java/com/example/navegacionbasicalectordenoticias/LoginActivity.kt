package com.example.navegacionbasicalectordenoticias

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.navegacionbasicalectordenoticias.databinding.ActivityLoginBinding
import com.example.navegacionbasicalectordenoticias.NewsActivity
import com.example.navegacionbasicalectordenoticias.SessionManager

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val user = binding.etUser.text.toString()
            val pass = binding.etPassword.text.toString()

            if (user == "admin" && pass == "1234") {
                SessionManager.saveSession(this, true)
                startActivity(Intent(this, NewsActivity::class.java))
                finish()
            }
        }
    }
}