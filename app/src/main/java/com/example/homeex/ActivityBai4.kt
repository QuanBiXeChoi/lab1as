package com.example.homeex

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ActivityBai4 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai4)

        val edtNumber = findViewById<EditText>(R.id.edtNumber)
        val edtBase = findViewById<EditText>(R.id.edtBase)
        val btnRun = findViewById<Button>(R.id.btnRun)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnRun.setOnClickListener {

            var number = edtNumber.text.toString().toInt()
            val base = edtBase.text.toString().toInt()

            var result = ""

            while (number > 0) {
                val remainder = number % base

                result = if (remainder >= 10)
                    (55 + remainder).toChar() + result
                else
                    remainder.toString() + result

                number /= base
            }

            txtResult.text = result
        }
    }
}