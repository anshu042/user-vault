package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etName)
        val etMonth = findViewById<EditText>(R.id.etMonth)
        val etDay = findViewById<EditText>(R.id.etDay)
        val etYear = findViewById<EditText>(R.id.etYear)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        val dbHelper = DatabaseHelper(this)

        btnSubmit.setOnClickListener {
            val name = etName.text.toString()
            val month = etMonth.text.toString()
            val day = etDay.text.toString()
            val year = etYear.text.toString()
            val email = etEmail.text.toString()

            if (name.isNotEmpty() && month.isNotEmpty() && day.isNotEmpty() && year.isNotEmpty() && email.isNotEmpty()) {
                val dob = "$month $day $year"
                val success = dbHelper.addUser(name, dob, email)
                if (success > -1) {
                    Toast.makeText(this, "Data Saved", Toast.LENGTH_SHORT).show()
                    
                    val intent = Intent(this, Activity2::class.java)
                    intent.putExtra("NAME", name)
                    intent.putExtra("DOB", dob)
                    intent.putExtra("EMAIL", email)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Save Failed", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
}