package com.example.calculatorapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var txtDisplay: TextView
    private var firstValue: Double = 0.0
    private var operator: String? = null
    private var isNewOp = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtDisplay = findViewById(R.id.txtDisplay)

        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot
        )

        for (id in numberButtons) {
            findViewById<Button>(id).setOnClickListener { onNumberClick(it as Button) }
        }

        findViewById<Button>(R.id.btnPlus).setOnClickListener { onOperatorClick("+") }
        findViewById<Button>(R.id.btnMinus).setOnClickListener { onOperatorClick("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { onOperatorClick("×") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { onOperatorClick("÷") }

        findViewById<Button>(R.id.btnClear).setOnClickListener {
            txtDisplay.text = "0"
            firstValue = 0.0
            operator = null
            isNewOp = true
        }

        findViewById<Button>(R.id.btnEqual).setOnClickListener {
            calculateResult()
        }
    }

    private fun onNumberClick(button: Button) {
        if (isNewOp) {
            txtDisplay.text = ""
        }
        isNewOp = false

        val currentText = txtDisplay.text.toString()
        val buttonText = button.text.toString()

        if (buttonText == "." && currentText.contains(".")) return
        
        if (currentText == "0" && buttonText != ".") {
            txtDisplay.text = buttonText
        } else {
            txtDisplay.append(buttonText)
        }
    }

    private fun onOperatorClick(op: String) {
        firstValue = txtDisplay.text.toString().toDoubleOrNull() ?: 0.0
        operator = op
        isNewOp = true
    }

    private fun calculateResult() {
        val secondValue = txtDisplay.text.toString().toDoubleOrNull() ?: 0.0
        var result = 0.0

        when (operator) {
            "+" -> result = firstValue + secondValue
            "-" -> result = firstValue - secondValue
            "×" -> result = firstValue * secondValue
            "÷" -> {
                if (secondValue != 0.0) {
                    result = firstValue / secondValue
                } else {
                    txtDisplay.text = "Error"
                    return
                }
            }
        }

        // Display result without decimal if it's a whole number
        txtDisplay.text = if (result % 1 == 0.0) {
            result.toInt().toString()
        } else {
            result.toString()
        }
        
        isNewOp = true
        operator = null
    }
}
