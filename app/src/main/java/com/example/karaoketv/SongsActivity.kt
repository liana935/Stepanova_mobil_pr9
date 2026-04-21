package com.example.karaoketv

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout

class SongsActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_songs)

        // Клик на песню "Ягода малинка" → переход на экран 4
        val songYagoda = findViewById<LinearLayout>(R.id.songYagoda)
        songYagoda.setOnClickListener {
            startActivity(Intent(this, LyricsActivity::class.java))
        }
    }
}