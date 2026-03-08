package com.example.homeex

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity


class ActivityBai6 : AppCompatActivity() {

    private fun gcd(a: Int, b: Int): Int {
        var x = a
        var y = b
        while (y != 0) {
            val r = x % y
            x = y
            y = r
        }
        return x
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai6)

        val edtA = findViewById<EditText>(R.id.edtA)
        val edtB = findViewById<EditText>(R.id.edtB)
        val btnRun = findViewById<Button>(R.id.btnRun)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnRun.setOnClickListener {

            val a = edtA.text.toString().toInt()
            val b = edtB.text.toString().toInt()

            val uscln = gcd(a, b)
            val bscnn = (a * b) / uscln

            txtResult.text = "USCLN = $uscln\nBSCNN = $bscnn"
        }
    }
}