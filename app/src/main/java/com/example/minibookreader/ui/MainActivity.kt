package com.example.minibookreader.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.minibookreader.R
import com.example.minibookreader.api.ApiClient
import com.example.minibookreader.databinding.ActivityMainBinding
import com.example.minibookreader.model.Book
import com.example.minibookreader.model.BookAdapter
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var rvBook: RecyclerView
    private lateinit var adapter: BookAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        rvBook = binding.RvBook
        rvBook.layoutManager = LinearLayoutManager(this)
        getAllBook()
    }

    private fun getAllBook() {
        lifecycleScope.launch {
            try {
                val response = ApiClient.service.getAllBook()
                println("get data from: " + response.message())
                if (response.isSuccessful) {
                    val book = response.body()
                    if (!book?.data.isNullOrEmpty()) {
                        println(book.data)
                        adapter = BookAdapter(book.data)
                        rvBook.adapter = adapter
                    } else {
                        println(book?.data)
                        Toast.makeText(this@MainActivity, "Book data empty", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@MainActivity, "Failed fecth data", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                println(e.message)
            }

        }
    }
}