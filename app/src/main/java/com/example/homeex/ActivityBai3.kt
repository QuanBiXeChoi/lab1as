package com.example.homeex

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ActivityBai3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai3)

        val edtN = findViewById<EditText>(R.id.edtN)
        val btnRun = findViewById<Button>(R.id.btnRun)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnRun.setOnClickListener {

            val n = edtN.text.toString().toInt()
            val map = linkedMapOf<Int, Int>()

            for (i in 1..n) {
                map[i] = i * i
            }

            txtResult.text = map.toString()
        }
    }
}
