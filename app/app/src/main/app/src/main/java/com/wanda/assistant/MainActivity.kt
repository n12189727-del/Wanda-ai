
package com.wanda.assistant

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity
import android.graphics.Color
import android.graphics.Typeface
import android.util.TypedValue
import androidx.core.app.ActivityCompat
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private lateinit var status: TextView
    private val micRequest = 41
    private val speechRequest = 42

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(7, 20, 38)
        window.navigationBarColor = Color.rgb(7, 20, 38)
        tts = TextToSpeech(this, this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 40, 32, 40)
            setBackgroundColor(Color.rgb(7, 20, 38))
        }

        val title = TextView(this).apply {
            text = "WANDA"
            setTextColor(Color.rgb(105, 210, 255))
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 38f)
            typeface = Typeface.create("sans-serif-light", Typeface.BOLD)
            gravity = Gravity.CENTER
        }
        val subtitle = TextView(this).apply {
            text = "YOUR PERSONAL AI ASSISTANT"
            setTextColor(Color.LTGRAY)
            setTextSize(12f)
            gravity = Gravity.CENTER
        }
        status = TextView(this).apply {
            text = "Namaste! Main WANDA hoon. Baat karne ke liye button dabao."
            setTextColor(Color.WHITE)
            setTextSize(18f)
            gravity = Gravity.CENTER
            setPadding(0, 44, 0, 44)
        }
        val talk = Button(this).apply {
            text = "🎙  WANDA SE BAAT KARO"
            textSize = 16f
            setOnClickListener { startListening() }
        }
        val note = TextView(this).apply {
            text = "Abhi: tap-to-talk prototype\nWake word 'WANDA' always-listening feature agle development phase mein hai."
            setTextColor(Color.rgb(170, 190, 210))
            setTextSize(13f)
            gravity = Gravity.CENTER
            setPadding(0, 30, 0, 0)
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(talk)
        layout.addView(note)
        setContentView(layout)
    }

    private fun startListening() {
        if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.RECORD_AUDIO), micRequest)
            return
        }
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "hi-IN")
            putExtra(RecognizerIntent.EXTRA_PROMPT, "WANDA sun rahi hai...")
        }
        try {
            status.text = "Sun rahi hoon..."
            startActivityForResult(intent, speechRequest)
        } catch (e: Exception) {
            status.text = "Speech recognition service available nahi hai. Google app / speech service check karo."
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == speechRequest && resultCode == RESULT_OK) {
            val spoken = data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull().orEmpty()
            if (spoken.isNotBlank()) {
                status.text = "Tumne kaha: $spoken"
                respond(spoken)
            } else {
                status.text = "Awaaz samajh nahi aayi. Dobara koshish karo."
            }
        }
    }

    private fun respond(spoken: String) {
        val lower = spoken.lowercase(Locale.ROOT)
        val answer = when {
            lower.contains("namaste") || lower.contains("hello") || lower.contains("hi") ->
                "Namaste! Main WANDA hoon. Bataiye, main aapki kya madad kar sakti hoon?"
            lower.contains("tumhara naam") || lower.contains("naam kya") ->
                "Mera naam WANDA hai."
            lower.contains("kaise ho") ->
                "Main bilkul theek hoon. Aap kaise hain?"
            else ->
                "Maine suna: $spoken. Abhi mera basic prototype mode hai. Agle version mein AI brain connect karenge."
        }
        status.text = answer
        tts?.speak(answer, TextToSpeech.QUEUE_FLUSH, null, "wanda_reply")
    }

    override fun onInit(statusCode: Int) {
        if (statusCode == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale("hi", "IN"))
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                this.statusSafe("Hindi voice phone mein available nahi hai. Text-to-speech settings mein Hindi voice install karo.")
            }
            // Android selects the installed Hindi voice. A female voice is not guaranteed on every device.
        }
    }

    private fun statusSafe(message: String) {
        if (::status.isInitialized) status.text = message
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}
