package com.example.minibookreader.ui

import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.example.minibookreader.databinding.ActivityContentBinding

class ContentActivity : AppCompatActivity() {

    private lateinit var binding: ActivityContentBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityContentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val chapterNumber = intent.getIntExtra("CHAPTER_NUMBER", 0)
        val chapterTitle = intent.getStringExtra("CHAPTER_TITLE") ?: "Chapter"
        val chapterContent = intent.getStringExtra("CHAPTER_CONTENT") ?: "No content available"

        supportActionBar?.apply {
            title = "Chapter $chapterNumber"
            subtitle = chapterTitle
            setDisplayHomeAsUpEnabled(true)
        }

        binding.tvChapterNumber.text = "Chapter $chapterNumber"
        binding.tvChapterTitle.text = chapterTitle
        binding.tvChapterContent.text = chapterContent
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