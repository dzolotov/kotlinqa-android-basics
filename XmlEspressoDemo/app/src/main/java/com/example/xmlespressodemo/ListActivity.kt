package com.example.xmlespressodemo

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListActivity : AppCompatActivity() {
    
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ItemAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.list_title)
        
        setupRecyclerView()
    }
    
    private fun setupRecyclerView() {
        recyclerView = findViewById(R.id.recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(this)
        
        // Создаем данные для списка
        val items = generateSampleData()
        adapter = ItemAdapter(items)
        recyclerView.adapter = adapter
    }
    
    private fun generateSampleData(): List<ListItem> {
        return (1..50).map { index ->
            ListItem(
                id = index,
                title = "Элемент $index",
                description = "Описание для элемента номер $index"
            )
        }
    }
    
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}

data class ListItem(
    val id: Int,
    val title: String,
    val description: String
)