package com.example.urq_ttd

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.urq_ttd.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val app = application as TddApp
        val textProvider = app.uiTextProvider
        val itemText = intent.getStringExtra(EXTRA_ITEM_TEXT).orEmpty()
        binding.detailTextView.text = textProvider.getClickedMessage(itemText)
    }

    companion object {
        const val EXTRA_ITEM_TEXT = "extra_item_text"
    }
}
