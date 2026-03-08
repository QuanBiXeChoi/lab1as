package com.example.homeex

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ActivityBai11 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai11)

        val edtInput = findViewById<EditText>(R.id.edtInput)
        val btnRun = findViewById<Button>(R.id.btnRun)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnRun.setOnClickListener {

            val text = edtInput.text.toString().trim()

            if (text.isEmpty()) {
                txtResult.text = "Không có dữ liệu"
                return@setOnClickListener
            }

            val words = text.split("\\s+".toRegex())
            val map = mutableMapOf<String, Int>()

            for (word in words) {
                map[word] = map.getOrDefault(word, 0) + 1
            }

            val result = StringBuilder()
            for ((word, count) in map) {
                result.append("$word : $count\n")
            }

            txtResult.text = result.toString()
        }
    }
}