package com.example.urq_ttd

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.urq_ttd.databinding.ActivityListBinding

class ListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityListBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val count = intent.getIntExtra(EXTRA_COUNT, 0)
        val app = application as TddApp
        val loader = app.itemListLoader
        val textProvider = app.uiTextProvider

        binding.itemRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.progressBar.visibility = View.VISIBLE

        loader.loadItems(count) { itemsFromLoader ->
            val items = itemsFromLoader.ifEmpty {
                (0 until count).map { index ->
                    ListItem(position = index, title = textProvider.getItemText(index))
                }
            }
            val adapter = ListAdapter(items) { clickedItem ->
                val detailIntent = Intent(this, DetailActivity::class.java).apply {
                    putExtra(DetailActivity.EXTRA_ITEM_TEXT, clickedItem.title)
                }
                startActivity(detailIntent)
            }
            binding.itemRecyclerView.adapter = adapter
            binding.progressBar.visibility = View.GONE
        }
    }

    companion object {
        const val EXTRA_COUNT = "extra_count"
    }
}
