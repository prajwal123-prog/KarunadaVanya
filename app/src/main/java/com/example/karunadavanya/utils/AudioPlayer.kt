package com.example.karunadavanya.utils

import android.content.Context
import android.media.MediaPlayer

object AudioPlayer {

    private var mediaPlayer: MediaPlayer? = null

    fun play(context: Context, soundRes: Int) {

        // Stop previous sound
        mediaPlayer?.release()

        // Create new player
        mediaPlayer = MediaPlayer.create(context, soundRes)

        mediaPlayer?.start()
    }
}