package com.example.ui.components

import android.media.AudioManager
import android.media.ToneGenerator

object SoundEffectPlayer {
    fun playBeep(toneIndex: Int, enabled: Boolean) {
        if (!enabled) return
        runCatching {
            val toneType = when (toneIndex) {
                1 -> ToneGenerator.TONE_DTMF_1
                2 -> ToneGenerator.TONE_DTMF_3
                3 -> ToneGenerator.TONE_DTMF_5
                4 -> ToneGenerator.TONE_DTMF_7
                else -> ToneGenerator.TONE_PROP_ACK
            }
            val generator = ToneGenerator(AudioManager.STREAM_MUSIC, 65)
            generator.startTone(toneType, 140)
        }
    }
}
