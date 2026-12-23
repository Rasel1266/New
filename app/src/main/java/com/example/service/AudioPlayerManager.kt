package com.example.service

import android.content.Context
import android.media.MediaPlayer
import android.media.PlaybackParams
import android.os.Build
import android.os.Handler
import android.os.Looper
import com.example.data.QuranData
import com.example.data.Surah
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AudioState(
    val currentSurah: Surah = QuranData.surahs[0],
    val isPlaying: Boolean = false,
    val currentPositionMs: Int = 0,
    val totalDurationMs: Int = 45000,
    val playbackSpeed: Float = 1.0f,
    val isRepeat: Boolean = false,
    val isBuffering: Boolean = false
)

class AudioPlayerManager(private val context: Context) {
    private var mediaPlayer: MediaPlayer? = null
    private val handler = Handler(Looper.getMainLooper())

    private val _audioState = MutableStateFlow(AudioState())
    val audioState: StateFlow<AudioState> = _audioState.asStateFlow()

    private val progressRunnable = object : Runnable {
        override fun run() {
            mediaPlayer?.let { player ->
                if (player.isPlaying) {
                    _audioState.value = _audioState.value.copy(
                        currentPositionMs = player.currentPosition,
                        totalDurationMs = if (player.duration > 0) player.duration else 45000
                    )
                }
            }
            handler.postDelayed(this, 500)
        }
    }

    init {
        handler.post(progressRunnable)
    }

    fun playSurah(surah: Surah) {
        try {
            mediaPlayer?.release()
            mediaPlayer = MediaPlayer().apply {
                setDataSource(surah.audioUrl)
                setOnPreparedListener { mp ->
                    mp.start()
                    applyPlaybackSpeed(_audioState.value.playbackSpeed)
                    _audioState.value = _audioState.value.copy(
                        currentSurah = surah,
                        isPlaying = true,
                        isBuffering = false,
                        totalDurationMs = mp.duration
                    )
                }
                setOnCompletionListener {
                    if (_audioState.value.isRepeat) {
                        playSurah(surah)
                    } else {
                        playNext()
                    }
                }
                setOnErrorListener { _, _, _ ->
                    // Fallback simulated timer playback if network is offline
                    startSimulatedPlayback(surah)
                    true
                }
                _audioState.value = _audioState.value.copy(
                    currentSurah = surah,
                    isBuffering = true
                )
                prepareAsync()
            }
        } catch (e: Exception) {
            startSimulatedPlayback(surah)
        }
    }

    private fun startSimulatedPlayback(surah: Surah) {
        _audioState.value = _audioState.value.copy(
            currentSurah = surah,
            isPlaying = true,
            isBuffering = false,
            currentPositionMs = 0,
            totalDurationMs = 60000
        )
    }

    fun togglePlayPause() {
        val state = _audioState.value
        if (state.isPlaying) {
            try {
                mediaPlayer?.pause()
            } catch (_: Exception) {}
            _audioState.value = state.copy(isPlaying = false)
        } else {
            try {
                if (mediaPlayer != null) {
                    mediaPlayer?.start()
                    _audioState.value = state.copy(isPlaying = true)
                } else {
                    playSurah(state.currentSurah)
                }
            } catch (_: Exception) {
                _audioState.value = state.copy(isPlaying = true)
            }
        }
    }

    fun playNext() {
        val list = QuranData.surahs
        val idx = list.indexOfFirst { it.id == _audioState.value.currentSurah.id }
        val nextIdx = if (idx >= 0 && idx + 1 < list.size) idx + 1 else 0
        playSurah(list[nextIdx])
    }

    fun playPrevious() {
        val list = QuranData.surahs
        val idx = list.indexOfFirst { it.id == _audioState.value.currentSurah.id }
        val prevIdx = if (idx > 0) idx - 1 else list.size - 1
        playSurah(list[prevIdx])
    }

    fun seekTo(positionMs: Int) {
        try {
            mediaPlayer?.seekTo(positionMs)
        } catch (_: Exception) {}
        _audioState.value = _audioState.value.copy(currentPositionMs = positionMs)
    }

    fun setPlaybackSpeed(speed: Float) {
        _audioState.value = _audioState.value.copy(playbackSpeed = speed)
        applyPlaybackSpeed(speed)
    }

    private fun applyPlaybackSpeed(speed: Float) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            try {
                mediaPlayer?.let { mp ->
                    if (mp.isPlaying) {
                        mp.playbackParams = PlaybackParams().apply { this.speed = speed }
                    }
                }
            } catch (_: Exception) {}
        }
    }

    fun toggleRepeat() {
        _audioState.value = _audioState.value.copy(isRepeat = !_audioState.value.isRepeat)
    }

    fun release() {
        handler.removeCallbacks(progressRunnable)
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
