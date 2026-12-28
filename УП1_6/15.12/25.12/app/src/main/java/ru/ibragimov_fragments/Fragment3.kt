package ru.ibragimov_fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import ru.ibragimov_fragments.databinding.Fragment3Binding

class Fragment3 : Fragment() {

    private lateinit var binding: Fragment3Binding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = Fragment3Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnCalc3.setOnClickListener {
            val x = binding.etX.text.toString().toDoubleOrNull() ?: 1.0
            val a = binding.etA.text.toString().toDoubleOrNull() ?: 0.0
            val y = binding.etY.text.toString().toDoubleOrNull() ?: 1.0
            val b = binding.etB.text.toString().toDoubleOrNull() ?: 0.0

            val priceChoc = a / x
            val priceToffee = b / y
            val ratio = priceChoc / priceToffee

            binding.tvResult3.text = "1 кг шоколадных: $priceChoc руб.\n" +
                    "1 кг ирисок: $priceToffee руб.\n" +
                    "Дороже в $ratio раз(а)"
        }
    }
}