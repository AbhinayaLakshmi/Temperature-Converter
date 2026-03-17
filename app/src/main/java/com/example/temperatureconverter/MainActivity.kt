package com.example.temperatureconverter

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val input = findViewById<EditText>(R.id.inputTemp)
        val radioCtoF = findViewById<RadioButton>(R.id.radioCtoF)
        val radioFtoC = findViewById<RadioButton>(R.id.radioFtoC)
        val btn = findViewById<Button>(R.id.btnConvert)
        val result = findViewById<TextView>(R.id.result)

        btn.setOnClickListener {

            val value = input.text.toString()

            if (value.isEmpty()) {
                Toast.makeText(this, "Enter temperature", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val temp = value.toDouble()

            if (radioCtoF.isChecked) {
                val f = (temp * 9/5) + 32
                result.text = "Fahrenheit: $f °F"

            } else if (radioFtoC.isChecked) {
                val c = (temp - 32) * 5/9
                result.text = "Celsius: $c °C"

            } else {
                Toast.makeText(this, "Select conversion type", Toast.LENGTH_SHORT).show()
            }
        }
    }
}