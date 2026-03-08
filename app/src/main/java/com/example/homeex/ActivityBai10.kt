package com.example.homeex

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ActivityBai10 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai10)

        val edtInput = findViewById<EditText>(R.id.edtInput)
        val btnRun = findViewById<Button>(R.id.btnRun)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnRun.setOnClickListener {

            val text = edtInput.text.toString().trim()

            if (text.isEmpty()) {
                txtResult.text = "Số từ: 0"
                return@setOnClickListener
            }

            val words = text.split("\\s+".toRegex())
            txtResult.text = "Số từ: ${words.size}"
        }
    }
}