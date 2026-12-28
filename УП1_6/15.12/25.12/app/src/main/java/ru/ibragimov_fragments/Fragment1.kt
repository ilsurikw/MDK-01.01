package ru.ibragimov_fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import ru.ibragimov_fragments.databinding.Fragment1Binding

class Fragment1 : Fragment() {

    private lateinit var binding: Fragment1Binding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = Fragment1Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnCalc1.setOnClickListener {
            val a = binding.etA.text.toString().toDoubleOrNull() ?: 0.0
            val b = binding.etB.text.toString().toDoubleOrNull() ?: 0.0
            val c = binding.etC.text.toString().toDoubleOrNull() ?: 0.0

            val v = a * b * c
            val s = 2 * (a * b + b * c + a * c)

            binding.tvResult1.text = "Объем V = $v\nПлощадь S = $s"
        }
    }
}