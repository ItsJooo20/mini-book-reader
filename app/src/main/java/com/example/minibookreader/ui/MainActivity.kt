package com.example.minibookreader.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.example.minibookreader.api.ApiClient
import com.example.minibookreader.databinding.ActivityMainBinding
import com.example.minibookreader.model.BookAdapter
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: BookAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        getAllBook()
    }

    private fun setupRecyclerView() {
        binding.RvBook.layoutManager = GridLayoutManager(this, 2)
    }

    private fun getAllBook() {
//        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val response = ApiClient.service.getAllBook()
//                binding.progressBar.visibility = View.GONE

                if (response.isSuccessful) {
                    val bookResponse = response.body()
                    if (bookResponse != null && !bookResponse.data.isNullOrEmpty()) {
                        adapter = BookAdapter(bookResponse.data) { selectedBook ->
                            val intent = Intent(this@MainActivity, ChapterActivity::class.java)
                            intent.putExtra("BOOK_ID", selectedBook.id)
                            intent.putExtra("BOOK_TITLE", selectedBook.title)
                            startActivity(intent)
                        }
                        binding.RvBook.adapter = adapter
                        Toast.makeText(this@MainActivity, "Loaded ${bookResponse.data.size} books", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(this@MainActivity, "No books found", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@MainActivity, "Failed: ${response.message()}", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
//                binding.progressBar.visibility = View.GONE
                Toast.makeText(this@MainActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                e.printStackTrace()
            }
        }
    }
}