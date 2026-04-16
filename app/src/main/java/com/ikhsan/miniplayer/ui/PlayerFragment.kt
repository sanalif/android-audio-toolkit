package com.ikhsan.miniplayer.ui.player

import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import com.ikhsan.miniplayer.R

class PlayerFragment : Fragment() {

    private lateinit var mediaPlayer: MediaPlayer
    private lateinit var seekBar: SeekBar
    private lateinit var handler: Handler

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val view = inflater.inflate(R.layout.fragment_player, container, false)

        val btnPlay = view.findViewById<Button>(R.id.btnPlay)
        val btnPause = view.findViewById<Button>(R.id.btnPause)
        val btnStop = view.findViewById<Button>(R.id.btnStop)
        seekBar = view.findViewById(R.id.seekBar)

        mediaPlayer = MediaPlayer.create(requireContext(), R.raw.music)
        mediaPlayer.isLooping = true
        
        handler = Handler()

        seekBar.max = mediaPlayer.duration

        btnPlay.setOnClickListener {
            mediaPlayer.start()
            updateSeekBar()
        }

        btnPause.setOnClickListener {
            mediaPlayer.pause()
        }

        btnStop.setOnClickListener {
            mediaPlayer.stop()
            mediaPlayer = MediaPlayer.create(requireContext(), R.raw.music)
        }

        return view
    }

    private fun updateSeekBar() {
        seekBar.progress = mediaPlayer.currentPosition
        if (mediaPlayer.isPlaying) {
            handler.postDelayed({ updateSeekBar() }, 500)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer.release()
    }
}
