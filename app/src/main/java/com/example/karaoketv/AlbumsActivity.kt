package com.example.karaoketv

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView

class AlbumsActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_albums)

        // Клик на альбом 2 → переход на экран песен
        val album2 = findViewById<ImageView>(R.id.album2)
        album2.setOnClickListener {
            startActivity(Intent(this, SongsActivity::class.java))
        }
    }
}