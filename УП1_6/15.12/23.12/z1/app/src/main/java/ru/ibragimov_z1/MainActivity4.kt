package ru.ibragimov_z1

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity4 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main4)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val v1 = intent.getDoubleExtra("v1", 0.0)
        val s1 = intent.getDoubleExtra("s1", 0.0)
        val s2 = intent.getDoubleExtra("s2", 0.0)
        val p2 = intent.getDoubleExtra("p2", 0.0)
        val price1 = intent.getDoubleExtra("price1", 0.0)
        val price2 = intent.getDoubleExtra("price2", 0.0)
        val ratio = intent.getDoubleExtra("ratio", 0.0)

        val tvAllResults: TextView = findViewById(R.id.tvAllResults)
        tvAllResults.text = "Задание 1: V = " + v1 + ", S = " + s1 + "\n\n" +
                "Задание 2: S = " + s2 + ", P = " + p2 + "\n\n" +
                "Задание 3: 1 кг (1) = " + price1 + ", 1 кг (2) = " + price2 + ", Дороже в " + ratio + " раз"

    }
}
