package com.example.homeex

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity


class ActivityBai7 : AppCompatActivity() {

    private fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        for (i in 2..Math.sqrt(n.toDouble()).toInt()) {
            if (n % i == 0) return false
        }
        return true
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai7)

        val edtN = findViewById<EditText>(R.id.edtN)
        val btnRun = findViewById<Button>(R.id.btnRun)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnRun.setOnClickListener {

            val n = edtN.text.toString().toInt()
            val result = StringBuilder()

            for (i in 2 until n) {
                if (isPrime(i)) result.append("$i ")
            }

            txtResult.text = result.toString()
        }
    }
}