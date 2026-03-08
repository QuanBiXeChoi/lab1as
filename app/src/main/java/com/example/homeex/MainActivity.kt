package com.example.homeex

import android.os.Bundle
import android.widget.Button
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttonIds = listOf(
            R.id.btnBai1, R.id.btnBai2, R.id.btnBai3,
            R.id.btnBai4, R.id.btnBai5, R.id.btnBai6,
            R.id.btnBai7, R.id.btnBai8, R.id.btnBai9,
            R.id.btnBai10, R.id.btnBai11, R.id.btnBai12,
            R.id.btnBai13, R.id.btnBai14, R.id.btnBai15
        )

        for(id in buttonIds.indices){
            val button = findViewById<Button>(buttonIds[id])
            button.setOnClickListener{
                val intent = Intent(this, getActivityClass(id + 1))
                startActivity(intent)
            }
        }
    }
    private fun getActivityClass(index: Int): Class<*> {
        return when (index) {
            1 -> ActivityBai1::class.java
            2 -> ActivityBai2::class.java
            3 -> ActivityBai3::class.java
            4 -> ActivityBai4::class.java
            5 -> ActivityBai5::class.java
            6 -> ActivityBai6::class.java
            7 -> ActivityBai7::class.java
            8 -> ActivityBai8::class.java
            9 -> ActivityBai9::class.java
            10 -> ActivityBai10::class.java
            11 -> ActivityBai11::class.java
            12 -> ActivityBai12::class.java
            13 -> ActivityBai13::class.java
            14 -> ActivityBai14::class.java
            15 -> ActivityBai15::class.java
            else -> ActivityBai1::class.java
        }
    }
}