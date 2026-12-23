package ru.ibragimov_z1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.abs

class MainActivity2 : AppCompatActivity() {

    var s2 = 0.0
    var p2 = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val v1 = intent.getDoubleExtra("v1", 0.0)
        val s1 = intent.getDoubleExtra("s1", 0.0)

        val etX1: EditText = findViewById(R.id.etX1)
        val etY1: EditText = findViewById(R.id.etY1)
        val etX2: EditText = findViewById(R.id.etX2)
        val etY2: EditText = findViewById(R.id.etY2)
        val tvResult2: TextView = findViewById(R.id.tvResult2)
        val btnCalc2: Button = findViewById(R.id.btnCalc2)
        val btnNext2: Button = findViewById(R.id.btnNext2)

        btnCalc2.setOnClickListener {
            val x1 = etX1.text.toString().toDoubleOrNull() ?: 0.0
            val y1 = etY1.text.toString().toDoubleOrNull() ?: 0.0
            val x2 = etX2.text.toString().toDoubleOrNull() ?: 0.0
            val y2 = etY2.text.toString().toDoubleOrNull() ?: 0.0

            val a = abs(x2 - x1)
            val b = abs(y2 - y1)
            s2 = a * b
            p2 = 2 * (a + b)

            tvResult2.text = "S = $s2\nP = $p2"
        }

        btnNext2.setOnClickListener {
            val nextIntent = Intent(this, MainActivity3::class.java)
            nextIntent.putExtra("v1", v1)
            nextIntent.putExtra("s1", s1)
            nextIntent.putExtra("s2", s2)
            nextIntent.putExtra("p2", p2)
            startActivity(nextIntent)
        }
    }
}
