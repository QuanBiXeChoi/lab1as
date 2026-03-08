package com.example.homeex

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ActivityBai2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai2)
        val edtNumber = findViewById<EditText>(R.id.edtNumber)
        val btnTinh = findViewById<Button>(R.id.btnTinh)
        val txtResult = findViewById<TextView>(R.id.txtResult)
        btnTinh.setOnClickListener {
            val n = edtNumber.text.toString().toIntOrNull()
            if (n == null || n < 0) {
                txtResult.text = "Vui lòng nhập số nguyên dương"
            }else{
                var factorial = 1L
                var expression = ""
                for (i in 1..n){
                    factorial *= i
                    expression += if (i == n) "$i" else "$i*"
                }
                txtResult.text = "$expression = $factorial"
            }
        }
    }
}
