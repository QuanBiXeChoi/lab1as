package com.example.homeex

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ActivityBai1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai1)

        val btnRun = findViewById<Button>(R.id.btnRun)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnRun.setOnClickListener {
            val result = StringBuilder()

            for(i in 10..200){
                if(i % 7 == 0 && i % 5 !=0){
                    result.append("$i, ")
                }
            }

            txtResult.text = result.toString()
        }
    }
}