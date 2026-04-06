package com.example.myapplication

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Activity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_2)

        val tvName = findViewById<TextView>(R.id.tvName)
        val tvDob = findViewById<TextView>(R.id.tvDob)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)

        val name = intent.getStringExtra("NAME")
        val dob = intent.getStringExtra("DOB")
        val email = intent.getStringExtra("EMAIL")

        tvName.text = name
        tvDob.text = dob
        tvEmail.text = email
    }
}