package com.example.homeex

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity


class ActivityBai8 : AppCompatActivity() {

    private fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        for (i in 2..Math.sqrt(n.toDouble()).toInt()) {
            if (n % i == 0) return false
        }
        return true
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai8)

        val btnRun = findViewById<Button>(R.id.btnRun)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnRun.setOnClickListener {

            val result = StringBuilder()

            for (i in 10000..99999) {
                if (isPrime(i)) result.append("$i ")
            }

            txtResult.text = result.toString()
        }
    }
}