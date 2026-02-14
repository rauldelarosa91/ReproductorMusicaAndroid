package com.example.myreproductor

import android.app.Dialog
import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Window
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var imgCover: ImageView
    private lateinit var txtSongName: TextView
    private lateinit var seekBar: SeekBar
    private lateinit var btnPlayPause: ImageButton
    private lateinit var btnPrevious: ImageButton
    private lateinit var btnNext: ImageButton
    private lateinit var btnToggleList: ImageButton

    private var mediaPlayer: MediaPlayer? = null
    private var currentIndex = 0
    private val handler = Handler(Looper.getMainLooper())

    private val songs = listOf(
        R.raw.cinematicaction,
        R.raw.cinematicinspirational,
        R.raw.epiccinema,
        R.raw.lovepiano
    )

    private val songNames = listOf(
        "Cinematic Action",
        "Cinematic Inspirational",
        "Epic Cinema",
        "Love Piano"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imgCover = findViewById(R.id.imgCover)
        txtSongName = findViewById(R.id.txtSongName)
        seekBar = findViewById(R.id.seekBar)
        btnPlayPause = findViewById(R.id.btnPlayPause)
        btnPrevious = findViewById(R.id.btnPrevious)
        btnNext = findViewById(R.id.btnNext)
        btnToggleList = findViewById(R.id.btnToggleList)

        btnPlayPause.setOnClickListener { playPause() }
        btnNext.setOnClickListener { nextSong() }
        btnPrevious.setOnClickListener { previousSong() }
        btnToggleList.setOnClickListener { showSongPopup() }

        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) mediaPlayer?.seekTo(progress)
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}
        })
    }

    private fun startSong() {
        stopSong()
        mediaPlayer = MediaPlayer.create(this, songs[currentIndex])
        mediaPlayer?.start()

        txtSongName.text = songNames[currentIndex]
        btnPlayPause.setImageResource(R.drawable.ic_pause)

        seekBar.max = mediaPlayer!!.duration
        updateSeekBar()

        mediaPlayer?.setOnCompletionListener { nextSong() }
    }

    private fun playPause() {
        mediaPlayer?.let {
            if (it.isPlaying) {
                it.pause()
                btnPlayPause.setImageResource(R.drawable.ic_play)
            } else {
                it.start()
                btnPlayPause.setImageResource(R.drawable.ic_pause)
            }
        } ?: startSong()
    }

    private fun stopSong() {
        mediaPlayer?.release()
        mediaPlayer = null
        seekBar.progress = 0
        btnPlayPause.setImageResource(R.drawable.ic_play)
    }

    private fun nextSong() {
        currentIndex = (currentIndex + 1) % songs.size
        startSong()
    }

    private fun previousSong() {
        currentIndex = if (currentIndex == 0) songs.size - 1 else currentIndex - 1
        startSong()
    }

    private fun updateSeekBar() {
        handler.postDelayed(object : Runnable {
            override fun run() {
                mediaPlayer?.let {
                    seekBar.progress = it.currentPosition
                    handler.postDelayed(this, 500)
                }
            }
        }, 0)
    }

    private fun showSongPopup() {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.popup_songs)
        dialog.setCancelable(true)

        val listViewPopup = dialog.findViewById<ListView>(R.id.listPopupSongs)

        listViewPopup.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            songNames
        )

        listViewPopup.setOnItemClickListener { _, _, position, _ ->
            currentIndex = position
            startSong()
            dialog.dismiss()
        }

        dialog.window?.setLayout(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        dialog.show()
    }

    override fun onDestroy() {
        super.onDestroy()
        stopSong()
    }
}
