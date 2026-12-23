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

class MainActivity1 : AppCompatActivity() {

    var v = 0.0
    var s = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main1)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etA: EditText = findViewById(R.id.etA)
        val etB: EditText = findViewById(R.id.etB)
        val etC: EditText = findViewById(R.id.etC)
        val tvResult1: TextView = findViewById(R.id.tvResult1)
        val btnCalc1: Button = findViewById(R.id.btnCalc1)
        val btnNext1: Button = findViewById(R.id.btnNext1)

        btnCalc1.setOnClickListener {
            val a = etA.text.toString().toDoubleOrNull() ?: 0.0
            val b = etB.text.toString().toDoubleOrNull() ?: 0.0
            val c = etC.text.toString().toDoubleOrNull() ?: 0.0

            v = a * b * c
            s = 2 * (a * b + b * c + a * c)
            tvResult1.text = "V = $v\nS = $s"
        }

        btnNext1.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            intent.putExtra("v1", v)
            intent.putExtra("s1", s)
            startActivity(intent)
        }
    }
}
