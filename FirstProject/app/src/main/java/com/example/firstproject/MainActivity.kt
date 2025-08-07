package com.example.firstproject

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var edittext: EditText
    lateinit var clickButton: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        edittext=findViewById(R.id.editname)
        clickButton=findViewById(R.id.myButton)

        clickButton.setOnClickListener {

            var username = edittext.text.toString()

            Toast.makeText(this,"Hello $username",Toast.LENGTH_LONG).show()
        }
    }
}