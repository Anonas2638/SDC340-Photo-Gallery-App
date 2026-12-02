package com.example.paphotogallery

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.GridView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity

// Anosha Naseri
// SDC340 - Week 4 Performance Assessment
// Personal Photo Gallery App
// December 2, 2026

class GalleryActivity : AppCompatActivity() {

    private val photoImages = intArrayOf(
        R.drawable.photo_beach,
        R.drawable.photo_cat,
        R.drawable.photo_aquarium,
        R.drawable.photo_flowers,
        R.drawable.photo_nature,
        R.drawable.photo_travel
    )

    private val photoNames = intArrayOf(
        R.string.photo_beach,
        R.string.photo_cat,
        R.string.photo_aquarium,
        R.string.photo_flowers,
        R.string.photo_nature,
        R.string.photo_travel
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gallery)

        supportActionBar?.apply {
            setDisplayShowHomeEnabled(true)
            setDisplayUseLogoEnabled(true)
            setIcon(R.mipmap.ic_launcher)
            title = getString(R.string.app_name)
        }

        val gridPhotos = findViewById<GridView>(R.id.gridPhotos)

        gridPhotos.adapter = object : BaseAdapter() {

            override fun getCount(): Int {
                return photoImages.size
            }

            override fun getItem(position: Int): Any {
                return photoImages[position]
            }

            override fun getItemId(position: Int): Long {
                return position.toLong()
            }

            override fun getView(
                position: Int,
                convertView: View?,
                parent: ViewGroup?
            ): View {

                val card = LinearLayout(this@GalleryActivity)
                card.orientation = LinearLayout.VERTICAL
                card.gravity = Gravity.CENTER
                card.setBackgroundColor(Color.WHITE)

                val image = ImageView(this@GalleryActivity)

                val height = (
                        135 * resources.displayMetrics.density
                        ).toInt()

                image.layoutParams = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    height
                )

                image.scaleType = ImageView.ScaleType.CENTER_CROP
                image.setImageResource(photoImages[position])
                image.contentDescription = getString(photoNames[position])

                val label = TextView(this@GalleryActivity)
                label.text = getString(photoNames[position])
                label.textSize = 17f
                label.gravity = Gravity.CENTER
                label.setTextColor(Color.parseColor("#382554"))
                label.setPadding(8, 16, 8, 16)

                card.addView(image)
                card.addView(label)

                return card
            }
        }

        gridPhotos.setOnItemClickListener { _, _, position, _ ->

            val intent = Intent(this, PhotoActivity::class.java)

            intent.putExtra("photo_id", photoImages[position])
            intent.putExtra("photo_name", getString(photoNames[position]))

            startActivity(intent)
        }
    }
}
