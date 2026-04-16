package com.ikhsan.miniplayer.ui.sound

import android.media.SoundPool
import android.os.Bundle
import android.view.*
import android.widget.Button
import androidx.fragment.app.Fragment
import com.ikhsan.miniplayer.R

class SoundFragment : Fragment() {

    private lateinit var soundPool: SoundPool
    private var shoot = 0
    private var boom = 0
    private var coin = 0

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val view = inflater.inflate(R.layout.fragment_sound, container, false)

        soundPool = SoundPool.Builder().setMaxStreams(3).build()

        shoot = soundPool.load(context, R.raw.shoot, 1)
        boom = soundPool.load(context, R.raw.boom, 1)
        coin = soundPool.load(context, R.raw.coin, 1)

        view.findViewById<Button>(R.id.btnShoot).setOnClickListener {
            soundPool.play(shoot,1f,1f,1,0,1f)
        }

        view.findViewById<Button>(R.id.btnBoom).setOnClickListener {
            soundPool.play(boom,1f,1f,1,0,1f)
        }

        view.findViewById<Button>(R.id.btnCoin).setOnClickListener {
            soundPool.play(coin,1f,1f,1,0,1f)
        }

        return view
    }

    override fun onDestroy() {
        super.onDestroy()
        soundPool.release()
    }
}