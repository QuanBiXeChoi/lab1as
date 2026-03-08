package com.example.homeex

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ActivityBai14 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai14)

        val edtMatrix = findViewById<EditText>(R.id.edtMatrix)
        val btnRun = findViewById<Button>(R.id.btnRun)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnRun.setOnClickListener {

            val input = edtMatrix.text.toString().trim()

            if (input.isEmpty()) {
                txtResult.text = "Chưa nhập ma trận"
                return@setOnClickListener
            }

            try {
                val rows = input.split("\n")

                val matrix = rows.map { row ->
                    row.trim()
                        .split("\\s+".toRegex())
                        .map { it.toInt() }
                        .toMutableList()
                }.toMutableList()

                val n = matrix.size
                val m = matrix[0].size

                if (matrix.any { it.size != m }) {
                    txtResult.text = "Các dòng phải có cùng số cột"
                    return@setOnClickListener
                }

                if (matrix.flatten().any { it <= 0 || it >= 100 }) {
                    txtResult.text = "Phần tử phải >0 và <100"
                    return@setOnClickListener
                }

                var max = Int.MIN_VALUE
                var maxRow = 0
                var maxCol = 0

                for (i in 0 until n) {
                    for (j in 0 until m) {
                        if (matrix[i][j] > max) {
                            max = matrix[i][j]
                            maxRow = i
                            maxCol = j
                        }
                    }
                }

                fun isPrime(x: Int): Boolean {
                    if (x < 2) return false
                    for (i in 2..Math.sqrt(x.toDouble()).toInt()) {
                        if (x % i == 0) return false
                    }
                    return true
                }

                val primeMatrix = matrix.map { row ->
                    row.map { if (isPrime(it)) it else 0 }
                }

                val sortedMatrix = matrix.map { it.toMutableList() }.toMutableList()

                for (col in 0 until m) {

                    val columnValues = mutableListOf<Int>()

                    for (row in 0 until n) {
                        columnValues.add(sortedMatrix[row][col])
                    }

                    columnValues.sort()

                    for (row in 0 until n) {
                        sortedMatrix[row][col] = columnValues[row]
                    }
                }

                var maxPrimeCount = 0
                var bestColumn = 0

                for (col in 0 until m) {
                    var count = 0
                    for (row in 0 until n) {
                        if (isPrime(matrix[row][col])) {
                            count++
                        }
                    }

                    if (count > maxPrimeCount) {
                        maxPrimeCount = count
                        bestColumn = col
                    }
                }

                txtResult.text = """
                    a) Max = $max tại [$maxRow][$maxCol]
                    
                    b) Ma trận chỉ giữ số nguyên tố:
                    ${primeMatrix.joinToString("\n") { it.joinToString(" ") }}
                    
                    c) Ma trận sau khi sắp xếp từng cột tăng dần:
                    ${sortedMatrix.joinToString("\n") { it.joinToString(" ") }}
                    
                    d) Cột có nhiều số nguyên tố nhất: $bestColumn
                    Số lượng số nguyên tố: $maxPrimeCount
                """.trimIndent()

            } catch (e: Exception) {
                txtResult.text = "Dữ liệu không hợp lệ"
            }
        }
    }
}