package com.example.apptarefas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val startButton = findViewById<Button>(R.id.startButton)
        val arrowButton = findViewById<Button>(R.id.arrowButton)

        val goToLogin = Intent(this, LoginActivity::class.java)

        startButton.setOnClickListener { startActivity(goToLogin) }
        arrowButton.setOnClickListener { startActivity(goToLogin) }
    }
}
