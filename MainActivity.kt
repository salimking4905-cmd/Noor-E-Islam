package com.salimking.nooreislam

import android.graphics.Color
import android.graphics.Typeface
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {

    private lateinit var contentContainer: LinearLayout
    private lateinit var detailText: TextView
    private lateinit var playerStatusText: TextView
    private lateinit var btnPlayPause: Button
    private lateinit var btnStop: Button

    private var mediaPlayer: MediaPlayer? = null
    private var currentAudioUrl: String? = null
    private var currentAudioTitle: String = ""
    private var isPrepared: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val rootLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#0D1B1E"))
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }

        // Top Header
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#132A2E"))
            setPadding(40, 56, 40, 40)
        }

        val titleView = TextView(this).apply {
            text = "نورِ اسلام — Noor-E-Islam"
            textSize = 24f
            setTextColor(Color.parseColor("#E6C15A"))
            setTypeface(typeface, Typeface.BOLD)
            gravity = Gravity.CENTER
        }

        val subtitleView = TextView(this).apply {
            text = "تلاوتِ قرآن • نعت خوانی • اسلامی تعلیمات و رہنمائی"
            textSize = 14f
            setTextColor(Color.parseColor("#DCE7E5"))
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 0)
        }

        header.addView(titleView)
        header.addView(subtitleView)
        rootLayout.addView(header)

        // Category Buttons Row
        val tabsLayout = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(24, 24, 24, 12)
            gravity = Gravity.CENTER
        }

        val btnTilawat = createTabButton("تلاوت") { showTilawatSection() }
        val btnNaat = createTabButton("نعت خوانی") { showNaatSection() }
        val btnIslamic = createTabButton("اسلامک سیکشن") { showIslamicSection() }

        tabsLayout.addView(btnTilawat)
        tabsLayout.addView(btnNaat)
        tabsLayout.addView(btnIslamic)
        rootLayout.addView(tabsLayout)

        // Scrollable Content Area
        val scrollView = ScrollView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
            setPadding(28, 12, 28, 16)
        }

        contentContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }

        detailText = TextView(this).apply {
            text = "کسی بھی کارڈ پر ٹیپ کر کے اس حصے کی تفصیل دیکھیں۔"
            textSize = 14f
            setTextColor(Color.parseColor("#F5E6B8"))
            setBackgroundColor(Color.parseColor("#183338"))
            setPadding(28, 20, 28, 20)
            visibility = View.GONE
        }

        scrollView.addView(contentContainer)
        rootLayout.addView(scrollView)
        rootLayout.addView(detailText)

        // Bottom Audio Player Bar
        val playerBar = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#132A2E"))
            setPadding(28, 20, 28, 28)
        }

        playerStatusText = TextView(this).apply {
            text = "آڈیو پلیئر تیار ہے — کسی کارڈ سے آڈیو چلائیں"
            textSize = 13f
            setTextColor(Color.parseColor("#E6C15A"))
            gravity = Gravity.CENTER
        }

        val controlsRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, 14, 0, 0)
        }

        btnPlayPause = Button(this).apply {
            text = "چلائیں / روکیں"
            textSize = 13f
            setTextColor(Color.parseColor("#0D1B1E"))
            setBackgroundColor(Color.parseColor("#E6C15A"))
            val params = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
            params.setMargins(0, 0, 10, 0)
            layoutParams = params
            setOnClickListener { togglePlayPause() }
        }

        btnStop = Button(this).apply {
            text = "بند کریں"
            textSize = 13f
            setTextColor(Color.parseColor("#F5E6B8"))
            setBackgroundColor(Color.parseColor("#24454B"))
            val params = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
            params.setMargins(10, 0, 0, 0)
            layoutParams = params
            setOnClickListener { stopAudio() }
        }

        controlsRow.addView(btnPlayPause)
        controlsRow.addView(btnStop)

        playerBar.addView(playerStatusText)
        playerBar.addView(controlsRow)
        rootLayout.addView(playerBar)

        setContentView(rootLayout)
        showTilawatSection()
    }

    private fun createTabButton(label: String, onClick: () -> Unit): Button {
        return Button(this).apply {
            text = label
            textSize = 14f
            setTextColor(Color.parseColor("#0D1B1E"))
            setBackgroundColor(Color.parseColor("#E6C15A"))
            val params = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
            params.setMargins(8, 0, 8, 0)
            layoutParams = params
            setOnClickListener { onClick() }
        }
    }

    private fun addSectionCard(
        heading: String,
        description: String,
        fullNote: String,
        audioUrl: String? = null,
        audioLabel: String? = null
    ) {
        val card = CardView(this).apply {
            radius = 24f
            cardElevation = 8f
            setCardBackgroundColor(Color.parseColor("#162F34"))
            val params = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 0, 0, 20)
            layoutParams = params
        }

        val inner = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 28, 32, 28)
        }

        val hView = TextView(this).apply {
            text = heading
            textSize = 18f
            setTextColor(Color.parseColor("#E6C15A"))
            setTypeface(typeface, Typeface.BOLD)
        }

        val dView = TextView(this).apply {
            text = description
            textSize = 14f
            setTextColor(Color.parseColor("#E8EFEF"))
            setPadding(0, 8, 0, 0)
        }

        inner.addView(hView)
        inner.addView(dView)

        if (audioUrl != null) {
            val audioBtn = Button(this).apply {
                text = audioLabel ?: "آڈیو چلائیں"
                textSize = 13f
                setTextColor(Color.parseColor("#0D1B1E"))
                setBackgroundColor(Color.parseColor("#E6C15A"))
                val btnParams = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
                btnParams.setMargins(0, 16, 0, 0)
                layoutParams = btnParams
                setOnClickListener {
                    playAudio(heading, audioUrl)
                }
            }
            inner.addView(audioBtn)
        }

        card.addView(inner)

        card.setOnClickListener {
            detailText.visibility = View.VISIBLE
            detailText.text = "$heading\n\n$fullNote"
        }

        contentContainer.addView(card)
    }

    private fun playAudio(title: String, url: String) {
        try {
            if (currentAudioUrl == url && mediaPlayer != null && isPrepared) {
                togglePlayPause()
                return
            }

            releasePlayer()
            currentAudioTitle = title
            currentAudioUrl = url
            isPrepared = false
            playerStatusText.text = "لوڈ ہو رہا ہے: $title"

            mediaPlayer = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .build()
                )
                setDataSource(url)
                setOnPreparedListener { mp ->
                    isPrepared = true
                    mp.start()
                    playerStatusText.text = "چل رہا ہے: $title"
                    btnPlayPause.text = "روکیں (Pause)"
                }
                setOnCompletionListener {
                    playerStatusText.text = "مکمل ہوا: $title"
                    btnPlayPause.text = "دوبارہ چلائیں"
                }
                setOnErrorListener { _, _, _ ->
                    isPrepared = false
                    playerStatusText.text = "آڈیو چلانے میں مسئلہ آیا (انٹرنیٹ یا لنک چیک کریں)"
                    btnPlayPause.text = "چلائیں / روکیں"
                    Toast.makeText(this@MainActivity, "آڈیو نہیں چل سکی", Toast.LENGTH_SHORT).show()
                    true
                }
                prepareAsync()
            }
        } catch (e: Exception) {
            playerStatusText.text = "آڈیو لنک درست نہیں یا دستیاب نہیں"
            Toast.makeText(this, "آڈیو لوڈ نہیں ہو سکی", Toast.LENGTH_SHORT).show()
        }
    }

    private fun togglePlayPause() {
        val mp = mediaPlayer
        if (mp != null && isPrepared) {
            if (mp.isPlaying) {
                mp.pause()
                playerStatusText.text = "روکا گیا: $currentAudioTitle"
                btnPlayPause.text = "جاری رکھیں (Play)"
            } else {
                mp.start()
                playerStatusText.text = "چل رہا ہے: $currentAudioTitle"
                btnPlayPause.text = "روکیں (Pause)"
            }
        } else if (currentAudioUrl != null) {
            playAudio(currentAudioTitle, currentAudioUrl!!)
        } else {
            Toast.makeText(this, "پہلے کسی تلاوت یا نعت کا بٹن دبائیں", Toast.LENGTH_SHORT).show()
        }
    }

    private fun stopAudio() {
        releasePlayer()
        currentAudioUrl = null
        isPrepared = false
        btnPlayPause.text = "چلائیں / روکیں"
        playerStatusText.text = "آڈیو بند کر دی گئی ہے"
    }

    private fun releasePlayer() {
        mediaPlayer?.let {
            try {
                if (it.isPlaying) {
                    it.stop()
                }
            } catch (_: Exception) {
            }
            it.release()
        }
        mediaPlayer = null
    }

    override fun onDestroy() {
        releasePlayer()
        super.onDestroy()
    }

    private fun showTilawatSection() {
        contentContainer.removeAllViews()
        detailText.visibility = View.GONE
        addSectionCard(
            "سورۃ الفاتحہ و منتخب تلاوت",
            "خوبصورت قراءت اور روزمرہ تلاوت کے لیے خاص حصہ",
            "اس حصے میں تلاوتِ قرآنِ مجید کی فہرست اور قاری حضرات کی تلاوت شامل ہے۔ یہاں آپ اپنی پسندیدہ MP3 تلاوت کے لنکس بھی لگا سکتے ہیں۔",
            audioUrl = "https://download.quranicaudio.com/quran/mishaari_raashid_al_aalaasii/001.mp3",
            audioLabel = "تلاوت سنیں"
        )
        addSectionCard(
            "منزل اور صبح و شام کی تلاوت",
            "برکت اور سکونِ قلب کے لیے منتخب آیات",
            "صبح و شام کی تلاوت اور مسنون اذکار و آیات کا سیکشن نورِ اسلام ایپ کے صارفین کے لیے تیار ہے۔"
        )
    }

    private fun showNaatSection() {
        contentContainer.removeAllViews()
        detailText.visibility = View.GONE
        addSectionCard(
            "ممتاز نعت خواں حضرات — حصہ اول",
            "مختلف نعت خوانوں کے کلام اور نعتیہ مجموعے",
            "یہاں مختلف نعت خواں حضرات کی نعتیں، منقبت اور نعتیہ کلام ترتیب سے شامل کیے جا سکتے ہیں۔ نیچے بٹن دبا کر آڈیو پلیئر ٹیسٹ کیا جا سکتا ہے، اور آپ اس لنک کی جگہ اپنی پسندیدہ نعت کا MP3 لنک بھی رکھ سکتے ہیں۔",
            audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3",
            audioLabel = "نعت / آڈیو سنیں"
        )
        addSectionCard(
            "ممتاز نعت خواں حضرات — حصہ دوم",
            "محافلِ میلاد اور خصوصی نعتیہ انتخاب",
            "نعت خوانی کے اس حصے میں نئے اور پرانے کلام کی کیٹیگریز بنائی جا سکتی ہیں تاکہ سامعین آسانی سے سن سکیں۔"
        )
    }

    private fun showIslamicSection() {
        contentContainer.removeAllViews()
        detailText.visibility = View.GONE
        addSectionCard(
            "احادیث و روزمرہ دعائیں",
            "صحیح احادیث اور روزمرہ زندگی کی مسنون دعائیں",
            "اس حصے میں روزمرہ کی دعائیں، مختصر احادیث اور اسلامی آداب شامل کیے گئے ہیں۔"
        )
        addSectionCard(
            "اسلامی معلومات اور نماز و اوقات",
            "دینی معلومات اور مفید اسلامی مواد",
            "یہاں نماز، وضو، روزہ، زکوٰۃ اور دیگر بنیادی اسلامی معلومات کے ساتھ ساتھ آپ کے ویب مواد (index.html / manifest.json) کا ربط بھی رکھا جا سکتا ہے۔"
        )
    }
}
