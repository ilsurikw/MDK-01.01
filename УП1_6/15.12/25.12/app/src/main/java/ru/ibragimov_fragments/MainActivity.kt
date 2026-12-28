package ru.ibragimov_fragments

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import ru.ibragimov_fragments.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        openFragment(Fragment1())

        binding.btnFrag1.setOnClickListener { openFragment(Fragment1()) }
        binding.btnFrag2.setOnClickListener { openFragment(Fragment2()) }
        binding.btnFrag3.setOnClickListener { openFragment(Fragment3()) }
    }

    private fun openFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}