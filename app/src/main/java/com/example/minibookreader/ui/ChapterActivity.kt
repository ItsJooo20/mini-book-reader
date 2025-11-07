package com.example.minibookreader.ui

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.minibookreader.api.ApiClient
import com.example.minibookreader.databinding.ActivityChapterBinding
import com.example.minibookreader.model.ChapterAdapter
import kotlinx.coroutines.launch

class ChapterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChapterBinding
    private lateinit var adapter: ChapterAdapter
    private var bookId: Int = -1
    private var bookTitle: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChapterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        bookId = intent.getIntExtra("BOOK_ID", -1)
        bookTitle = intent.getStringExtra("BOOK_TITLE") ?: "Chapters"

        supportActionBar?.apply {
            title = bookTitle
            setDisplayHomeAsUpEnabled(true)
        }

        setupRecyclerView()

        if (bookId != -1) {
            loadChapters()
        } else {
            Toast.makeText(this, "Invalid book ID", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun setupRecyclerView() {
        binding.rvChapters.layoutManager = LinearLayoutManager(this)
    }

    private fun loadChapters() {
        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val response = ApiClient.service.getAllChapters(bookId)
                binding.progressBar.visibility = View.GONE

                if (response.isSuccessful) {
                    val chapterResponse = response.body()
                    if (chapterResponse != null && !chapterResponse.data.isNullOrEmpty()) {
                        adapter = ChapterAdapter(chapterResponse.data) { selectedChapter ->
                            // Navigate to ContentActivity
                            val intent = Intent(this@ChapterActivity, ContentActivity::class.java)
                            intent.putExtra("CHAPTER_ID", selectedChapter.id)
                            intent.putExtra("CHAPTER_NUMBER", selectedChapter.chapter_number)
                            intent.putExtra("CHAPTER_TITLE", selectedChapter.title)
                            intent.putExtra("CHAPTER_CONTENT", selectedChapter.content)
                            startActivity(intent)
                        }
                        binding.rvChapters.adapter = adapter
                        binding.tvChapterCount.text = "${chapterResponse.data.size} Chapters"
                        Toast.makeText(this@ChapterActivity, "Loaded ${chapterResponse.data.size} chapters", Toast.LENGTH_SHORT).show()
                    } else {
                        binding.tvChapterCount.text = "No chapters"
                        Toast.makeText(this@ChapterActivity, "No chapters available", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@ChapterActivity, "Failed: ${response.message()}", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                binding.progressBar.visibility = View.GONE
                Toast.makeText(this@ChapterActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                e.printStackTrace()
            }
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}