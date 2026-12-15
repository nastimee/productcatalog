package com.example.pz4nointernet

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        ProductRepository.initialize()

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerProducts)
        recyclerView.layoutManager = GridLayoutManager(this, 2)
        recyclerView.adapter = ProductRecyclerAdapter(
            ProductRepository.products,
            onProductClick = { },
            onEditClick = { },
            onDeleteClick = { }
        )
    }
}
