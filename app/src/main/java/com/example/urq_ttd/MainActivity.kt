package com.example.urq_ttd

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.urq_ttd.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.nextButton.setOnClickListener {
            val countText = binding.inputEditText.text?.toString().orEmpty()
            val count = countText.toIntOrNull() ?: 0
            if (count <= 0) {
                Toast.makeText(this, "Please enter a positive number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(this, ListActivity::class.java).apply {
                putExtra(ListActivity.EXTRA_COUNT, count)
            }
            startActivity(intent)
        }
    }
}