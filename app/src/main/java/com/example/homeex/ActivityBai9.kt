package com.example.homeex

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ActivityBai9 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai9)

        val edtN = findViewById<EditText>(R.id.edtN)
        val btnRun = findViewById<Button>(R.id.btnRun)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnRun.setOnClickListener {

            var n = edtN.text.toString().toInt()
            val result = StringBuilder()

            var i = 2
            while (n > 1) {
                while (n % i == 0) {
                    result.append("$i x ")
                    n /= i
                }
                i++
            }

            txtResult.text = result.toString().removeSuffix(" x ")
        }
    }
}