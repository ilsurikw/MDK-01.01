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

class MainActivity3 : AppCompatActivity() {

    var price1 = 0.0
    var price2 = 0.0
    var ratio = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val v1 = intent.getDoubleExtra("v1", 0.0)
        val s1 = intent.getDoubleExtra("s1", 0.0)
        val s2 = intent.getDoubleExtra("s2", 0.0)
        val p2 = intent.getDoubleExtra("p2", 0.0)

        val etX: EditText = findViewById(R.id.etX)
        val etA: EditText = findViewById(R.id.etA)
        val etY: EditText = findViewById(R.id.etY)
        val etB: EditText = findViewById(R.id.etB)
        val tvResult3: TextView = findViewById(R.id.tvResult3)
        val btnCalc3: Button = findViewById(R.id.btnCalc3)
        val btnNext3: Button = findViewById(R.id.btnNext3)

        btnCalc3.setOnClickListener {
            val x = etX.text.toString().toDoubleOrNull() ?: 1.0
            val a = etA.text.toString().toDoubleOrNull() ?: 0.0
            val y = etY.text.toString().toDoubleOrNull() ?: 1.0
            val b = etB.text.toString().toDoubleOrNull() ?: 0.0

            price1 = if (x != 0.0) a / x else 0.0
            price2 = if (y != 0.0) b / y else 0.0
            ratio = if (price2 != 0.0) price1 / price2 else 0.0

            tvResult3.text = "1 кг (1) = $price1\n1 кг (2) = $price2\nДороже в $ratio раз"
        }

        btnNext3.setOnClickListener {
            val nextIntent = Intent(this, MainActivity4::class.java)
            nextIntent.putExtra("v1", v1)
            nextIntent.putExtra("s1", s1)
            nextIntent.putExtra("s2", s2)
            nextIntent.putExtra("p2", p2)
            nextIntent.putExtra("price1", price1)
            nextIntent.putExtra("price2", price2)
            nextIntent.putExtra("ratio", ratio)
            startActivity(nextIntent)
        }
    }
}
