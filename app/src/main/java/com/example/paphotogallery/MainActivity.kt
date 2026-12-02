package com.example.paphotogallery

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

// Anosha Naseri
// SDC340 - Week 4 Performance Assessment
// Personal Photo Gallery App
// December 2, 2026

class MainActivity : AppCompatActivity() {

    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.hide()

        handler.postDelayed({
            val intent = Intent(this, GalleryActivity::class.java)
            startActivity(intent)
            finish()
        }, 5000)
    }

    override fun onDestroy() {
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }
}
