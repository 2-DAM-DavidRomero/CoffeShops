package com.example.coffeshops

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        val datos = mutableListOf(
            Card("Antico Caffè Greco", "St. Italy, Rome", R.drawable.images),
            Card("Coffee Room", "St. Germany, Berlin", R.drawable.images1),
            Card("Coffee Ibiza", "St. Colon, Madrid", R.drawable.images2),
            Card("Pudding Coffee Shop", "St. Diagonal, Barcelona", R.drawable.images3),
            Card("L'Express", "St. Picadilly Circus, London", R.drawable.images4),
            Card("Coffee Corner", "St. Àngel Guimerà, Valencia", R.drawable.images5),
            Card("Sweet Cup", "St. Kinkerstraat, Amsterdam", R.drawable.images6)
        )

        recyclerView.layoutManager = GridLayoutManager(this,1)
        recyclerView.adapter = CardAdapter(datos)

    }
}