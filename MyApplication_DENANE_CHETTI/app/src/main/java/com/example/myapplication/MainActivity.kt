package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity


class MainActivity : ComponentActivity() {
    private lateinit var enter : Button
    private lateinit var open : Intent

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        enter = findViewById(R.id.enter)
        open = Intent(this, HomeActivity::class.java)
        buttonClick()
    }

    private fun buttonClick() {
        enter.setOnClickListener{
            startActivity(open)
        }
    }
}