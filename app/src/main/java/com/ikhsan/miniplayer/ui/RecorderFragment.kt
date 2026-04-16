package com.ikhsan.miniplayer.ui.recorder

import android.Manifest
import android.content.pm.PackageManager
import android.media.MediaPlayer
import android.media.MediaRecorder
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.core.app.ActivityCompat
import androidx.fragment.app.Fragment
import com.ikhsan.miniplayer.R
import java.io.File

class RecorderFragment : Fragment() {

    private var recorder: MediaRecorder? = null
    private var player: MediaPlayer? = null
    private lateinit var fileName: String
    private var isRecording = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_recorder, container, false)

        val btnRecord = view.findViewById<Button>(R.id.btnRecord)
        val btnPlay = view.findViewById<Button>(R.id.btnPlay)
        val tvStatus = view.findViewById<TextView>(R.id.tvStatus)

        fileName = requireContext().externalCacheDir?.absolutePath + "/record.3gp"

        // DEFAULT STATUS
        tvStatus.text = "Siap merekam"

        btnRecord.setOnClickListener {
            if (!checkPermission()) {
                requestPermission()
                return@setOnClickListener
            }

            if (!isRecording) {
                startRecording(tvStatus, btnRecord)
            } else {
                stopRecording(tvStatus, btnRecord)
            }
        }

        btnPlay.setOnClickListener {
            playRecording(tvStatus)
        }

        return view
    }

    // START RECORD
    private fun startRecording(tvStatus: TextView, btnRecord: Button) {
        try {
            recorder = MediaRecorder().apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP)
                setOutputFile(fileName)
                setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB)
                prepare()
                start()
            }

            isRecording = true
            tvStatus.text = "Sedang merekam..."
            btnRecord.text = "Stop Recording"

        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "Gagal mulai rekaman", Toast.LENGTH_SHORT).show()
        }
    }

    //  STOP RECORD
    private fun stopRecording(tvStatus: TextView, btnRecord: Button) {
        try {
            recorder?.apply {
                stop()
                release()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        recorder = null
        isRecording = false
        tvStatus.text = "Rekaman tersimpan"
        btnRecord.text = "Record"
    }

    // PLAY RECORD
    private fun playRecording(tvStatus: TextView) {
        val file = File(fileName)

        if (!file.exists()) {
            Toast.makeText(context, "Belum ada rekaman", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            player?.release()
            player = MediaPlayer().apply {
                setDataSource(fileName)
                prepare()
                start()
            }

            tvStatus.text = " Memutar rekaman"

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    // 🔐 CHECK PERMISSION
    private fun checkPermission(): Boolean {
        return ActivityCompat.checkSelfPermission(
            requireContext(),
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
    }

    // REQUEST PERMISSION
    private fun requestPermission() {
        ActivityCompat.requestPermissions(
            requireActivity(),
            arrayOf(Manifest.permission.RECORD_AUDIO),
            1
        )
    }

    // HANDLE RESULT
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        if (requestCode == 1 &&
            grantResults.isNotEmpty() &&
            grantResults[0] == PackageManager.PERMISSION_GRANTED
        ) {
            Toast.makeText(context, "Permission Granted", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(context, "Permission Denied", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        recorder?.release()
        player?.release()
    }
}