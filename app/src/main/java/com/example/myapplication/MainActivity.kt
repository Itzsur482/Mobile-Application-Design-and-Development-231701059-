package com.example.myapplication

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    var count = 0
    var fontSize = 20f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtTitle = findViewById<TextView>(R.id.txtTitle)
        val btnFontSize = findViewById<Button>(R.id.btnFontSize)
        val btnFontColor = findViewById<Button>(R.id.btnFontColor)
        val btnBgColor = findViewById<Button>(R.id.btnBgColor)
        val txtCount = findViewById<TextView>(R.id.txtCount)
        val btnCheckIn = findViewById<Button>(R.id.btnCheckIn)
        val btnCheckOut = findViewById<Button>(R.id.btnCheckOut)
        val edtWeight = findViewById<EditText>(R.id.edtWeight)
        val edtHeight = findViewById<EditText>(R.id.edtHeight)
        val btnBMI = findViewById<Button>(R.id.btnBMI)
        val txtBMIResult = findViewById<TextView>(R.id.txtBMIResult)
        val edtTemp = findViewById<EditText>(R.id.edtTemp)
        val btnCelsius = findViewById<Button>(R.id.btnCelsius)
        val btnFahrenheit = findViewById<Button>(R.id.btnFahrenheit)
        val btnClear = findViewById<Button>(R.id.btnClear)
        val txtTempResult = findViewById<TextView>(R.id.txtTempResult)

        // GUI COMPONENTS
        btnFontSize.setOnClickListener {
            fontSize += 2
            txtTitle.textSize = fontSize
        }

        btnFontColor.setOnClickListener {
            txtTitle.setTextColor(Color.GREEN)
        }

        btnBgColor.setOnClickListener {
            window.decorView.setBackgroundColor(Color.BLUE)
        }

        // CHECK IN / CHECK OUT
        btnCheckIn.setOnClickListener {
            count++
            txtCount.text = count.toString()
        }

        btnCheckOut.setOnClickListener {
            if (count > 0) count--
            txtCount.text = count.toString()
        }

        // BMI CALCULATOR
        btnBMI.setOnClickListener {
            val weight = edtWeight.text.toString().toDoubleOrNull()
            val heightCm = edtHeight.text.toString().toDoubleOrNull()

            if (weight != null && heightCm != null) {
                val heightM = heightCm / 100
                val bmi = weight / (heightM * heightM)
                txtBMIResult.text = "Your BMI: %.2f".format(bmi)
            } else {
                txtBMIResult.text = "Enter valid values"
            }
        }

        // TEMPERATURE CONVERTER
        btnCelsius.setOnClickListener {
            val temp = edtTemp.text.toString().toDoubleOrNull()
            if (temp != null) {
                txtTempResult.text = (temp * 9 / 5 + 32).toString()
            } else {
                txtTempResult.text = "Please enter the temperature"
            }
        }

        btnFahrenheit.setOnClickListener {
            val temp = edtTemp.text.toString().toDoubleOrNull()
            if (temp != null) {
                txtTempResult.text = ((temp - 32) * 5 / 9).toString()
            } else {
                txtTempResult.text = "Please enter the temperature"
            }
        }

        btnClear.setOnClickListener {
            edtTemp.text.clear()
            txtTempResult.text = ""
        }
    }
}
