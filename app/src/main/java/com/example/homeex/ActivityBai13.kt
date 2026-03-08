package com.example.homeex

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ActivityBai13 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai13)

        val edtArray = findViewById<EditText>(R.id.edtArray)
        val edtX = findViewById<EditText>(R.id.edtX)
        val btn = findViewById<Button>(R.id.btnRun)
        val result = findViewById<TextView>(R.id.txtResult)

        btn.setOnClickListener {

            val numbers = edtArray.text.toString()
                .trim()
                .split("\\s+".toRegex())
                .map { it.toInt() }
                .toMutableList()

            if (numbers.any { it <= 0 || it >= 100 }) {
                result.text = "Phần tử phải >0 và <100"
                return@setOnClickListener
            }
            var max1 = Int.MIN_VALUE
            var max2 = Int.MIN_VALUE
            var index1 = -1
            var index2 = -1

            for (i in numbers.indices) {
                if (numbers[i] > max1) {
                    max2 = max1
                    index2 = index1
                    max1 = numbers[i]
                    index1 = i
                } else if (numbers[i] > max2 && numbers[i] != max1) {
                    max2 = numbers[i]
                    index2 = i
                }
            }

            numbers.sort()
            val x = edtX.text.toString().toInt()
            numbers.add(x)
            numbers.sort()

            result.text = """ 
                Max1 = $max1 tại vị trí $index1
                Max2 = $max2 tại vị trí $index2
                Mảng tăng dần: ${numbers.joinToString(" ")}
            """.trimIndent()
        }
    }
}