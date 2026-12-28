package ru.ibragimov_fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import ru.ibragimov_fragments.databinding.Fragment2Binding
import kotlin.math.abs

class Fragment2 : Fragment() {

    private lateinit var binding: Fragment2Binding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = Fragment2Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnCalc2.setOnClickListener {
            val x1 = binding.etX1.text.toString().toDoubleOrNull() ?: 0.0
            val y1 = binding.etY1.text.toString().toDoubleOrNull() ?: 0.0
            val x2 = binding.etX2.text.toString().toDoubleOrNull() ?: 0.0
            val y2 = binding.etY2.text.toString().toDoubleOrNull() ?: 0.0

            val a = abs(x2 - x1)
            val b = abs(y2 - y1)
            val s = a * b
            val p = 2 * (a + b)

            binding.tvResult2.text = "Площадь S = $s\nПериметр P = $p"
        }
    }
}