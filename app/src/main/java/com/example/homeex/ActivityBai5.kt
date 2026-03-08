package com.example.homeex

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ActivityBai5 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai5)

        val edtN = findViewById<EditText>(R.id.edtN)
        val btnRun = findViewById<Button>(R.id.btnRun)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnRun.setOnClickListener {

            val n = edtN.text.toString().toInt()

            var a = 0L
            var b = 1L

            val result = StringBuilder()

            repeat(n) {
                result.append("$a ")
                val temp = a + b
                a = b
                b = temp
            }

            txtResult.text = result.toString()
        }
    }
}