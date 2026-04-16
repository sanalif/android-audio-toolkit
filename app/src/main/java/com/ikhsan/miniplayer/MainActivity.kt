package com.ikhsan.miniplayer

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.fragment.app.Fragment
import com.ikhsan.miniplayer.ui.player.PlayerFragment
import com.ikhsan.miniplayer.ui.sound.SoundFragment
import com.ikhsan.miniplayer.ui.recorder.RecorderFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_nav)

        loadFragment(PlayerFragment())

        bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_player -> loadFragment(PlayerFragment())
                R.id.nav_sound -> loadFragment(SoundFragment())
                R.id.nav_recorder -> loadFragment(RecorderFragment())
            }
            true
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.frame_container, fragment)
            .commit()
    }
}