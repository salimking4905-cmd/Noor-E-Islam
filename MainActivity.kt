package com.salimking.nooreislam

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

data class AudioItem(
    val title: String,
    val subtitle: String,
    val details: String,
    val rawResId: Int? = null,
    val mp3Url: String? = null,
    val externalUrl: String? = null,
    val externalButtonText: String = "لنک کھولیں"
)

class MainActivity : AppCompatActivity() {

    private lateinit var contentContainer: LinearLayout
    private lateinit var detailText: TextView
    private lateinit var playerStatusText: TextView
    private lateinit var btnPlayPause: Button
    private lateinit var btnStop: Button

    private var mediaPlayer: MediaPlayer? = null
    private var currentTrackKey: String? = null
    private var currentAudioTitle: String = ""
    private var isPrepared: Boolean = false

    private val youtubeChannelUrl = "https://youtube.com/@muhammadhashimnigar?si=gLGlWs2dyxt6BBB-"
    private val facebookProfileUrl = "https://www.facebook.com/profile.php?id=61570713492584"
    private val tiktokProfileUrl = "https://www.tiktok.com/@muhammadhashimnigar"

    private val naatList = listOf(
        AudioItem(
            title = "آف لائن نعت شریف (1)",
            subtitle = "نعت خواں: محمد ہاشم نگار • ایپ میں محفوظ (Offline)",
            details = "یہ نعت ایپ کے اندر (res/raw/naat1.mp3) محفوظ ہے اور انٹرنیٹ کے بغیر بھی چل سکتی ہے۔",
            rawResId = R.raw.naat1
        ),
        AudioItem(
            title = "آف لائن نعت شریف (2)",
            subtitle = "نعت خواں: محمد ہاشم نگار • ایپ میں محفوظ (Offline)",
            details = "یہ نعت ایپ کے اندر (res/raw/naat2.mp3) محفوظ ہے اور انٹرنیٹ کے بغیر بھی چل سکتی ہے۔",
            rawResId = R.raw.naat2
        ),
        AudioItem(
            title = "نعت شریف — کلامِ محمد ہاشم نگار (Spotify 1)",
            subtitle = "نعت خواں: محمد ہاشم نگار • Spotify ٹریک",
            details = "محمد ہاشم نگار کا کلام / نعت شریف۔ Spotify پر سننے کے لیے نیچے بٹن دبائیں۔",
            externalUrl = "https://open.spotify.com/track/2ODkCk1butPWxvX40naB4m?si=z1gZNMNFS46OM_894QB2SQ&utm_source=copy-link",
            externalButtonText = "Spotify پر سنیں"
        ),
        AudioItem(
            title = "نعت شریف — کلامِ محمد ہاشم نگار (Spotify 2)",
            subtitle = "نعت خواں: محمد ہاشم نگار • Spotify ٹریک",
            details = "محمد ہاشم نگار کا کلام / نعت شریف۔ Spotify پر سننے کے لیے نیچے بٹن دبائیں۔",
            externalUrl = "https://open.spotify.com/track/2gk0UCqDz3J0qbM1qw5Vro?si=p-scztnjRGiXnvFj9ctzZg&utm_source=copy-link",
            externalButtonText = "Spotify پر سنیں"
        )
    )

    private val tilawatList = listOf(
        AudioItem(
            title = "سورۃ الفاتحہ — قاری مشاری راشد",
            subtitle = "تلاوتِ قرآنِ مجید • آن لائن MP3 آڈیو",
            details = "روزمرہ تلاوت اور سکونِ قلب کے لیے سورۃ الفاتحہ کی تلاوت۔",
            mp3Url = "https://download.quranicaudio.com/quran/mishaari_raashid_al_aalaasii/001.mp3"
        )
    )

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

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setBackgroundColor(Color.parseColor("#132A2E"))
            setPadding(32, 48, 32, 32)
        }

        val appIconView = ImageView(this).apply {
            val size = 120
            layoutParams = LinearLayout.LayoutParams(size, size).apply {
                setMargins(0, 0, 24, 0)
            }
            scaleType = ImageView.ScaleType.CENTER_CROP
            setImageResource(R.drawable.app_logo)
        }

        val headerTextBox = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        }

        val titleView = TextView(this).apply {
            text = "نورِ اسلام • Noor-E-Islam"
            textSize = 21f
            setTextColor(Color.parseColor("#E6C15A"))
            setTypeface(typeface, Typeface.BOLD)
        }

        val subtitleView = TextView(this).apply {
            text = "آف لائن نعتیں • تلاوت • تعارف و آن لائن چینلز"
            textSize = 13f
            setTextColor(Color.parseColor("#DCE7E5"))
            setPadding(0, 6, 0, 0)
        }

        headerTextBox.addView(titleView)
        headerTextBox.addView(subtitleView)
        header.addView(appIconView)
        header.addView(headerTextBox)
        rootLayout.addView(header)

        val tabsLayout = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(16, 18, 16, 10)
            gravity = Gravity.CENTER
        }

        tabsLayout.addView(createTabButton("تلاوت") { renderAudioSection(tilawatList) })
        tabsLayout.addView(createTabButton("نعت خوانی") { renderAudioSection(naatList) })
        tabsLayout.addView(createTabButton("اباؤٹ") { renderAboutSection() })
        tabsLayout.addView(createTabButton("آن لائن") { renderOnlineSection() })
        rootLayout.addView(tabsLayout)

        val scrollView = ScrollView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
            setPadding(24, 10, 24, 14)
        }

        contentContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }

        detailText = TextView(this).apply {
            text = ""
            textSize = 14f
            setTextColor(Color.parseColor("#F5E6B8"))
            setBackgroundColor(Color.parseColor("#183338"))
            setPadding(28, 18, 28, 18)
            visibility = View.GONE
        }

        scrollView.addView(contentContainer)
        rootLayout.addView(scrollView)
        rootLayout.addView(detailText)

        val playerBar = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#132A2E"))
            setPadding(26, 16, 26, 22)
        }

        playerStatusText = TextView(this).apply {
            text = "آڈیو پلیئر تیار ہے — آف لائن یا آن لائن آڈیو چلائیں"
            textSize = 13f
            setTextColor(Color.parseColor("#E6C15A"))
            gravity = Gravity.CENTER
        }

        val controlsRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 0)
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
        renderAudioSection(naatList)
    }

    private fun createTabButton(label: String, onClick: () -> Unit): Button {
        return Button(this).apply {
            text = label
            textSize = 12f
            setTextColor(Color.parseColor("#0D1B1E"))
            setBackgroundColor(Color.parseColor("#E6C15A"))
            val params = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
            params.setMargins(4, 0, 4, 0)
            layoutParams = params
            setOnClickListener { onClick() }
        }
    }

    private fun renderAboutSection() {
        contentContainer.removeAllViews()
        detailText.visibility = View.GONE

        val aboutCard = createBaseCard()
        val inner = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(32, 32, 32, 32)
        }

        val photoView = ImageView(this).apply {
            val size = 220
            layoutParams = LinearLayout.LayoutParams(size, size).apply {
                setMargins(0, 0, 0, 18)
            }
            scaleType = ImageView.ScaleType.CENTER_CROP
            val resId = resources.getIdentifier("my_photo", "drawable", packageName)
            if (resId != 0) {
                setImageResource(resId)
            } else {
                setImageResource(R.drawable.app_logo)
            }
        }

        val nameTv = TextView(this).apply {
            text = "محمد ہاشم نگار"
            textSize = 21f
            setTextColor(Color.parseColor("#E6C15A"))
            setTypeface(typeface, Typeface.BOLD)
            gravity = Gravity.CENTER
        }

        val roleTv = TextView(this).apply {
            text = "نعت خواں • بانیِ نورِ اسلام ایپ"
            textSize = 14f
            setTextColor(Color.parseColor("#F5E6B8"))
            gravity = Gravity.CENTER
            setPadding(0, 6, 0, 14)
        }

        val bioTv = TextView(this).apply {
            text = "میرا نام محمد ہاشم نگار ہے اور میں ایک نعت خواں ہوں۔ اس ایپ کے ذریعے میری نعتیں، حمد و کلام، تلاوت اور آن لائن چینلز کے روابط ایک جگہ یکجا کیے گئے ہیں۔"
            textSize = 14f
            setTextColor(Color.parseColor("#E8EFEF"))
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 18)
        }

        inner.addView(photoView)
        inner.addView(nameTv)
        inner.addView(roleTv)
        inner.addView(bioTv)

        val socialLinks = listOf(
            "YouTube چینل کھولیں" to youtubeChannelUrl,
            "Facebook پیج کھولیں" to facebookProfileUrl,
            "TikTok اکاؤنٹ کھولیں" to tiktokProfileUrl
        )

        for ((label, url) in socialLinks) {
            val btn = Button(this).apply {
                text = label
                textSize = 13f
                setTextColor(Color.parseColor("#0D1B1E"))
                setBackgroundColor(Color.parseColor("#E6C15A"))
                val p = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
                p.setMargins(0, 8, 0, 0)
                layoutParams = p
                setOnClickListener { openExternalLink(url) }
            }
            inner.addView(btn)
        }

        aboutCard.addView(inner)
        contentContainer.addView(aboutCard)
    }

    private fun renderAudioSection(items: List<AudioItem>) {
        contentContainer.removeAllViews()
        detailText.visibility = View.GONE

        for (item in items) {
            val card = createBaseCard()
            val inner = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(30, 26, 30, 26)
            }

            val titleTv = TextView(this).apply {
                text = item.title
                textSize = 17f
                setTextColor(Color.parseColor("#E6C15A"))
                setTypeface(typeface, Typeface.BOLD)
            }

            val subTv = TextView(this).apply {
                text = item.subtitle
                textSize = 13f
                setTextColor(Color.parseColor("#DCE7E5"))
                setPadding(0, 6, 0, 0)
            }

            inner.addView(titleTv)
            inner.addView(subTv)

            if (item.rawResId != null) {
                val playRawBtn = Button(this).apply {
                    text = "آف لائن نعت چلائیں"
                    textSize = 13f
                    setTextColor(Color.parseColor("#0D1B1E"))
                    setBackgroundColor(Color.parseColor("#E6C15A"))
                    val p = LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                    )
                    p.setMargins(0, 14, 0, 0)
                    layoutParams = p
                    setOnClickListener { playRawAudio(item.title, item.rawResId) }
                }
                inner.addView(playRawBtn)
            } else if (item.mp3Url != null) {
                val playUrlBtn = Button(this).apply {
                    text = "آن لائن آڈیو چلائیں"
                    textSize = 13f
                    setTextColor(Color.parseColor("#0D1B1E"))
                    setBackgroundColor(Color.parseColor("#E6C15A"))
                    val p = LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                    )
                    p.setMargins(0, 14, 0, 0)
                    layoutParams = p
                    setOnClickListener { playUrlAudio(item.title, item.mp3Url) }
                }
                inner.addView(playUrlBtn)
            }

            if (item.externalUrl != null) {
                val extBtn = Button(this).apply {
                    text = item.externalButtonText
                    textSize = 13f
                    setTextColor(Color.parseColor("#F5E6B8"))
                    setBackgroundColor(Color.parseColor("#24454B"))
                    val p = LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                    )
                    p.setMargins(0, 10, 0, 0)
                    layoutParams = p
                    setOnClickListener { openExternalLink(item.externalUrl) }
                }
                inner.addView(extBtn)
            }

            card.addView(inner)
            card.setOnClickListener {
                detailText.visibility = View.VISIBLE
                detailText.text = "${item.title}\n\n${item.details}"
            }
            contentContainer.addView(card)
        }
    }

    private fun renderOnlineSection() {
        contentContainer.removeAllViews()
        detailText.visibility = View.GONE

        val channelsCard = createBaseCard()
        val inner = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(30, 26, 30, 26)
        }

        val heading = TextView(this).apply {
            text = "محمد ہاشم نگار — آن لائن چینلز اور مواد"
            textSize = 17f
            setTextColor(Color.parseColor("#E6C15A"))
            setTypeface(typeface, Typeface.BOLD)
        }

        val desc = TextView(this).apply {
            text = "نئی نعتوں، حمد و کلام اور آن لائن رسائی کے لیے نیچے دیے گئے بٹنز استعمال کریں:"
            textSize = 13f
            setTextColor(Color.parseColor("#DCE7E5"))
            setPadding(0, 8, 0, 8)
        }

        inner.addView(heading)
        inner.addView(desc)

        val socialLinks = listOf(
            "YouTube چینل کھولیں" to youtubeChannelUrl,
            "Facebook پیج کھولیں" to facebookProfileUrl,
            "TikTok اکاؤنٹ کھولیں" to tiktokProfileUrl
        )

        for ((label, url) in socialLinks) {
            val btn = Button(this).apply {
                text = label
                textSize = 13f
                setTextColor(Color.parseColor("#0D1B1E"))
                setBackgroundColor(Color.parseColor("#E6C15A"))
                val p = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
                p.setMargins(0, 8, 0, 0)
                layoutParams = p
                setOnClickListener { openExternalLink(url) }
            }
            inner.addView(btn)
        }

        val previewBtn = Button(this).apply {
            text = "ایپ کے اندر آن لائن چینل ویو کھولیں"
            textSize = 13f
            setTextColor(Color.parseColor("#F5E6B8"))
            setBackgroundColor(Color.parseColor("#24454B"))
            val p = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            p.setMargins(0, 12, 0, 0)
            layoutParams = p
            setOnClickListener { openInAppWebView(youtubeChannelUrl) }
        }
        inner.addView(previewBtn)

        channelsCard.addView(inner)
        contentContainer.addView(channelsCard)
    }

    private fun openInAppWebView(url: String) {
        contentContainer.removeAllViews()
        detailText.visibility = View.VISIBLE
        detailText.text = "آن لائن موڈ کھلا ہے — واپس جانے کے لیے اوپر کسی ٹیب پر ٹیپ کریں۔"

        val webView = WebView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                950
            )
            settings.javaScriptEnabled = true
            webViewClient = WebViewClient()
            loadUrl(url)
        }
        contentContainer.addView(webView)
    }

    private fun createBaseCard(): CardView {
        return CardView(this).apply {
            radius = 24f
            cardElevation = 8f
            setCardBackgroundColor(Color.parseColor("#162F34"))
            val params = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 0, 0, 18)
            layoutParams = params
        }
    }

    private fun openExternalLink(url: String) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (_: Exception) {
            Toast.makeText(this, "لنک نہیں کھل سکا", Toast.LENGTH_SHORT).show()
        }
    }

    private fun playRawAudio(title: String, resId: Int) {
        try {
            val key = "raw:$resId"
            if (currentTrackKey == key && mediaPlayer != null && isPrepared) {
                togglePlayPause()
                return
            }

            releasePlayer()
            currentTrackKey = key
            currentAudioTitle = title
            isPrepared = false

            val mp = MediaPlayer.create(this, resId)
            if (mp == null) {
                playerStatusText.text = "آف لائن نعت لوڈ نہیں ہو سکی"
                return
            }

            mediaPlayer = mp.apply {
                isPrepared = true
                setOnCompletionListen
