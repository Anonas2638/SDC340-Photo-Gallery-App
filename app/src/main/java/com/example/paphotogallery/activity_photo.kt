package com.example.paphotogallery

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// Anosha Naseri
// SDC340 - Week 4 Performance Assessment
// Personal Photo Gallery App
// December 2, 2026

class PhotoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_photo)

        supportActionBar?.apply {
            setDisplayShowHomeEnabled(true)
            setDisplayUseLogoEnabled(true)
            setIcon(R.mipmap.ic_launcher)
            title = getString(R.string.app_name)
        }

        val imgLargePhoto = findViewById<ImageView>(
            R.id.imgLargePhoto
        )

        val txtPhotoName = findViewById<TextView>(
            R.id.txtPhotoName
        )

        val btnBackGallery = findViewById<Button>(
            R.id.btnBackGallery
        )

        val photoId = intent.getIntExtra(
            "photo_id",
            R.drawable.photo_beach
        )

        val photoName = intent.getStringExtra(
            "photo_name"
        ) ?: "Photo"

        imgLargePhoto.setImageResource(photoId)
        imgLargePhoto.contentDescription = photoName
        txtPhotoName.text = photoName

        btnBackGallery.setOnClickListener {
            finish()
        }
    }
}
