package com.example.currencyconverter

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var editText: EditText
    lateinit var button: Button
    lateinit var textView: TextView

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        editText=findViewById(R.id.editText)
        button=findViewById(R.id.button4)
        textView=findViewById(R.id.text2)

        button.setBackgroundColor(Color.parseColor("#FF9A9E"))
        button.setTextColor(Color.WHITE)
        textView.setTextColor(Color.parseColor("#8A7C7C"))

        button.setOnClickListener {
            var currency = editText.text.toString()
            var currencyDoule= currency.toDouble()
            var ruppes=currencyConversion(currencyDoule)

            textView.text=ruppes.toString()
        }


    }

    fun currencyConversion(usd: Double): Double{
        return usd*88.7
    }
}