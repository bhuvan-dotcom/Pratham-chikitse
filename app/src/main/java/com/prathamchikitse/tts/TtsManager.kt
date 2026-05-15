package com.prathamchikitse.tts

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class TtsManager(context: Context) {
    private var tts: TextToSpeech? = null
    private var ready = false

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            ready = status == TextToSpeech.SUCCESS
            if (ready) {
                tts?.setSpeechRate(0.9f)
                tts?.setPitch(1.0f)
            }
        }
    }

    fun speak(text: String, kannada: Boolean) {
        val engine = tts ?: return
        if (!ready) return
        engine.language = if (kannada) Locale("kn", "IN") else Locale.ENGLISH
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "first_aid_instruction")
    }

    fun stop() {
        tts?.stop()
    }

    fun shutdown() {
        tts?.shutdown()
        tts = null
    }
}
