package com.example.homeex

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ActivityBai12 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai12)

        val edtS1 = findViewById<EditText>(R.id.edtS1)
        val edtS2 = findViewById<EditText>(R.id.edtS2)
        val btnCheck = findViewById<Button>(R.id.btnCheck)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnCheck.setOnClickListener {
            val s1 = edtS1.text.toString()
            val s2 = edtS2.text.toString()

            if (s1.contains(s2)) {
                txtResult.text = "s1 có chứa s2"
            } else {
                txtResult.text = "s1 không chứa s2"
            }
        }
    }
}