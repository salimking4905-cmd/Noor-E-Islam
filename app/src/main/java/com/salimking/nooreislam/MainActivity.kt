package com.salimking.nooreislam

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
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

    private val youtubeChannelUrl = "https://youtube.com/@muhammadhashimnigar?si=gLG1Ws2dyxt6888-"
    private val facebookProfileUrl = "https://www.facebook.com/profile.php?id=61570713402584"
    private val tiktokProfileUrl = "https://www.tiktok.com/@muhammadhashimnigar"

    private val naatList = listOf(
        AudioItem(
            title = "آف لائن نعت شریف (1)",
            subtitle = "(Offline) نعت خواں: محمد ہاشم نگار • ایپ میں محفوظ",
            details = "یہ آڈیو ایپ کے اندر (res/raw/naat1.mp3) محفوظ ہے اور انٹرنیٹ کے بغیر بھی چل سکتی ہے۔",
            rawResId = R.raw.naat1
        ),
        AudioItem(
            title = "آف لائن نعت شریف (2)",
            subtitle = "(Offline) نعت خواں: محمد ہاشم نگار • ایپ میں محفوظ",
            details = "یہ آڈیو ایپ کے اندر (res/raw/naat2.mp3) محفوظ ہے اور انٹرنیٹ کے بغیر بھی چل سکتی ہے۔",
            rawResId = R.raw.naat2
        ),
        AudioItem(
            title = "نعت شریف — کلام محمد ہاشم نگار (Spotify 1)",
            subtitle = "آڈیو ٹریک • Spotify • نعت خواں: محمد ہاشم نگار",
            details = "یہ نعت Spotify پر موجود ہے۔ نیچے دیے گئے بٹن سے آپ اسے Spotify میں کھول یا سن سکتے ہیں۔",
            externalUrl = "https://open.spotify.com/track/20DxC1butFkxvX40nuB4W?si=z1gZMWFS460M_B94QB25Q&utm_source=copy-link",
            externalButtonText = "Spotify پر سنیں"
        ),
        AudioItem(
            title = "نعت شریف — کلام محمد ہاشم نگار (Spotify 2)",
            subtitle = "آڈیو ٹریک • Spotify • نعت خواں: محمد ہاشم نگار",
            details = "یہ نعت Spotify پر موجود ہے۔ نیچے دیے گئے بٹن سے آپ اسے Spotify میں کھول یا سن سکتے ہیں۔",
            externalUrl = "https://open.spotify.com/track/2jGcOUCcdlr2J0qBM1qsVr?si=p-scznjRSiXnvf-0ctz2g&utm_source=copy-link",
            externalButtonText = "Spotify پر سنیں"
        )
    )

    private val tilawatList = listOf(
        AudioItem(
            title = "تلاوت کلام پاک — منتخب حصہ",
            subtitle = "قرآن مجید کی خوبصورت تلاوت اور روحانی سکون",
            details = "اس سیکشن میں تلاوت قرآن مجید کی فہرست شامل ہے۔ مستقبل میں مزید آڈیو ٹریک یا لنکس یہاں شامل کیے جا سکتے ہیں۔"
        ),
        AudioItem(
            title = "صبح و شام کے اذکار و تلاوت",
            subtitle = "برکت اور قلبی سکون کے لیے منتخب آیات",
            details = "روزمرہ تلاوت اور اذکار کے لیے مخصوص حصہ۔"
        )
    )

    private val islamicList = listOf(
        AudioItem(
            title = "اسلامی تعلیمات و رہنمائی",
            subtitle = "دینی معلومات، اصلاح اور پیغامات",
            details = "اس سیکشن میں اسلامی تعلیمات، اصلاحی مضامین اور مفید رہنمائی شامل کی جا سکتی ہے۔"
        ),
        AudioItem(
            title = "نعت و ادب کا پیغام",
            subtitle = "محبت رسول ﷺ اور ادبی نعتیہ کلام",
            details = "محمد ہاشم نگار کی نعتیہ کاوشوں اور دینی پیغامات کے لیے مخصوص سیکشن۔"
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

        // Top Header with Logo
        val headerLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.parseColor("#132A2E"))
            setPadding(36, 40, 36, 36)
        }

        val logoView = ImageView(this).apply {
            val resId = resources.getIdentifier("app_logo", "drawable", packageName)
            if (resId != 0) {
                setImageResource(resId)
            }
            layoutParams = LinearLayout.LayoutParams(190, 190).apply {
                bottomMargin = 16
            }
            scaleType = ImageView.ScaleType.FIT_CENTER
        }

        val titleView = TextView(this).apply {
            text = "نورِ اسلام — Noor-E-Islam"
            textSize = 23f
            setTextColor(Color.parseColor("#E6C15A"))
            setTypeface(typeface, Typeface.BOLD)
            gravity = Gravity.CENTER
        }

        val subtitleView = TextView(this).apply {
            text = "نعت خوانی • تلاوت قرآن • اسلامی پیغامات • محمد ہاشم نگار"
            textSize = 13f
            setTextColor(Color.parseColor("#DCE7E5"))
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 0)
        }

        headerLayout.addView(logoView)
        headerLayout.addView(titleView)
        headerLayout.addView(subtitleView)
        rootLayout.addView(headerLayout)

        // Navigation Tabs Row 1
        val tabsRow1 = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(20, 20, 20, 10)
            gravity = Gravity.CENTER
        }

        val btnNaat = createTabButton("نعت خوانی") { showNaatSection() }
        val btnTilawat = createTabButton("تلاوت") { showTilawatSection() }
        val btnIslamic = createTabButton("اسلامک سیکشن") { showIslamicSection() }

        tabsRow1.addView(btnNaat)
        tabsRow1.addView(btnTilawat)
        tabsRow1.addView(btnIslamic)
        rootLayout.addView(tabsRow1)

        // Navigation Tabs Row 2
        val tabsRow2 = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(20, 0, 20, 16)
            gravity = Gravity.CENTER
        }

        val btnSocial = createTabButton("سوشل لنکس") { showSocialSection() }
        val btnAbout = createTabButton("پروفائل / اباؤٹ") { showAboutSection() }

        tabsRow2.addView(btnSocial)
        tabsRow2.addView(btnAbout)
        rootLayout.addView(tabsRow2)

        // Audio Player Bar
        val playerCard = CardView(this).apply {
            radius = 24f
            setCardBackgroundColor(Color.parseColor("#183338"))
            cardElevation = 6f
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(24, 0, 24, 16)
            }
        }

        val playerInner = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 20, 24, 20)
        }

        playerStatusText = TextView(this).apply {
            text = "آڈیو پلیئر تیار ہے — کسی نعت یا تلاوت کو منتخب کریں"
            textSize = 14f
            setTextColor(Color.parseColor("#F5E6B3"))
            setTypeface(typeface, Typeface.BOLD)
            gravity = Gravity.RIGHT
            layoutDirection = View.LAYOUT_DIRECTION_RTL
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
            setTypeface(typeface, Typeface.BOLD)
            background = createRoundedDrawable("#E6C15A", 18f)
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f).apply {
                rightMargin = 10
            }
            setOnClickListener { togglePlayPause() }
        }

        btnStop = Button(this).apply {
            text = "بند کریں"
            textSize = 13f
            setTextColor(Color.WHITE)
            setTypeface(typeface, Typeface.BOLD)
            background = createRoundedDrawable("#6E2626", 18f)
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f).apply {
                leftMargin = 10
            }
            setOnClickListener { stopAudio() }
        }

        controlsRow.addView(btnPlayPause)
        controlsRow.addView(btnStop)
        playerInner.addView(playerStatusText)
        playerInner.addView(controlsRow)
        playerCard.addView(playerInner)
        rootLayout.addView(playerCard)

        // Scrollable Content Area
        val scrollView = ScrollView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
            setPadding(24, 0, 24, 16)
        }

        contentContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }

        scrollView.addView(contentContainer)
        rootLayout.addView(scrollView)

        // Bottom Details Box
        val detailBox = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#132A2E"))
            setPadding(28, 22, 28, 26)
        }

        detailText = TextView(this).apply {
            text = "خوش آمدید! محمد ہاشم نگار کی آف لائن نعتیں، تلاوت، سوشل لنکس اور پروفائل دیکھنے کے لیے اوپر بٹن استعمال کریں۔"
            textSize = 14f
            setTextColor(Color.parseColor("#DCE7E5"))
            gravity = Gravity.RIGHT
            layoutDirection = View.LAYOUT_DIRECTION_RTL
        }

        detailBox.addView(detailText)
        rootLayout.addView(detailBox)

        setContentView(rootLayout)

        // Default Section
        showNaatSection()
    }

    private fun createTabButton(label: String, onClick: () -> Unit): Button {
        return Button(this).apply {
            text = label
            textSize = 13f
            setTextColor(Color.parseColor("#0D1B1E"))
            setTypeface(typeface, Typeface.BOLD)
            background = createRoundedDrawable("#E6C15A", 18f)
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f).apply {
                setMargins(6, 0, 6, 0)
            }
            setOnClickListener { onClick() }
        }
    }

    private fun createActionButton(label: String, bgHex: String, textHex: String, onClick: () -> Unit): Button {
        return Button(this).apply {
            text = label
            textSize = 13f
            setTextColor(Color.parseColor(textHex))
            setTypeface(typeface, Typeface.BOLD)
            background = createRoundedDrawable(bgHex, 16f)
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = 12
            }
            setOnClickListener { onClick() }
        }
    }

    private fun createRoundedDrawable(colorHex: String, radiusPx: Float): GradientDrawable {
        return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = radiusPx
            setColor(Color.parseColor(colorHex))
        }
    }

    private fun clearAndSetSectionTitle(heading: String) {
        contentContainer.removeAllViews()
        val headingView = TextView(this).apply {
            text = heading
            textSize = 18f
            setTextColor(Color.parseColor("#E6C15A"))
            setTypeface(typeface, Typeface.BOLD)
            gravity = Gravity.RIGHT
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            setPadding(4, 4, 4, 12)
        }
        contentContainer.addView(headingView)
    }

    private fun showNaatSection() {
        clearAndSetSectionTitle("نعت خوانی — محمد ہاشم نگار")
        for (item in naatList) {
            contentContainer.addView(createAudioCard(item))
        }
    }

    private fun showTilawatSection() {
        clearAndSetSectionTitle("تلاوت کلام پاک")
        for (item in tilawatList) {
            contentContainer.addView(createAudioCard(item))
        }
    }

    private fun showIslamicSection() {
        clearAndSetSectionTitle("اسلامک سیکشن")
        for (item in islamicList) {
            contentContainer.addView(createAudioCard(item))
        }
    }

    private fun showSocialSection() {
        clearAndSetSectionTitle("آفیشل سوشل لنکس")

        val card = CardView(this).apply {
            radius = 24f
            setCardBackgroundColor(Color.parseColor("#162F34"))
            cardElevation = 6f
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 16
            }
        }

        val inner = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 22, 24, 22)
        }

        val infoText = TextView(this).apply {
            text = "محمد ہاشم نگار کے آفیشل چینلز اور اکاؤنٹس:"
            textSize = 15f
            setTextColor(Color.parseColor("#F5E6B3"))
            setTypeface(typeface, Typeface.BOLD)
            gravity = Gravity.RIGHT
            layoutDirection = View.LAYOUT_DIRECTION_RTL
        }

        inner.addView(infoText)

        inner.addView(
            createActionButton("YouTube چینل کھولیں", "#B91C1C", "#FFFFFF") {
                openExternalUrl(youtubeChannelUrl)
            }
        )

        inner.addView(
            createActionButton("Facebook پروفائل کھولیں", "#1D4ED8", "#FFFFFF") {
                openExternalUrl(facebookProfileUrl)
            }
        )

        inner.addView(
            createActionButton("TikTok اکاؤنٹ کھولیں", "#27272A", "#FFFFFF") {
                openExternalUrl(tiktokProfileUrl)
            }
        )

        inner.addView(
            createActionButton("ایپ کے اندر ویب ویو دیکھیں", "#234E52", "#E6C15A") {
                showInAppWebView(youtubeChannelUrl, "نورِ اسلام — ویب ویو")
            }
        )

        card.addView(inner)
        contentContainer.addView(card)
    }

    private fun showAboutSection() {
        clearAndSetSectionTitle("نعت خواں پروفائل و تعارف")

        val card = CardView(this).apply {
            radius = 24f
            setCardBackgroundColor(Color.parseColor("#162F34"))
            cardElevation = 6f
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 16
            }
        }

        val inner = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(26, 26, 26, 26)
        }

        val photoView = ImageView(this).apply {
            val resId = resources.getIdentifier("my_photo", "drawable", packageName)
            if (resId != 0) {
                setImageResource(resId)
            }
            layoutParams = LinearLayout.LayoutParams(240, 240).apply {
                bottomMargin = 16
            }
            scaleType = ImageView.ScaleType.CENTER_CROP
        }

        val nameView = TextView(this).apply {
            text = "محمد ہاشم نگار"
            textSize = 20f
            setTextColor(Color.parseColor("#E6C15A"))
            setTypeface(typeface, Typeface.BOLD)
            gravity = Gravity.CENTER
        }

        val roleView = TextView(this).apply {
            text = "نعت خواں • نورِ اسلام ایپ"
            textSize = 14f
            setTextColor(Color.parseColor("#DCE7E5"))
            gravity = Gravity.CENTER
            setPadding(0, 6, 0, 14)
        }

        val bioView = TextView(this).apply {
            text = "نورِ اسلام ایپ محمد ہاشم نگار کی نعت خوانی، تلاوت اور اسلامی پیغامات کے لیے تیار کی گئی ہے تاکہ سامعین آسانی سے آڈیو سن سکیں اور آفیشل صفحات تک رسائی حاصل کر سکیں۔"
            textSize = 14f
            setTextColor(Color.parseColor("#DCE7E5"))
            gravity = Gravity.RIGHT
            layoutDirection = View.LAYOUT_DIRECTION_RTL
        }

        inner.addView(photoView)
        inner.addView(nameView)
        inner.addView(roleView)
        inner.addView(bioView)
        card.addView(inner)
        contentContainer.addView(card)
    }

    private fun createAudioCard(item: AudioItem): CardView {
        val card = CardView(this).apply {
            radius = 22f
            setCardBackgroundColor(Color.parseColor("#162F34"))
            cardElevation = 6f
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 16
            }
        }

        val inner = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 20, 24, 20)
        }

        val titleTv = TextView(this).apply {
            text = item.title
            textSize = 17f
            setTextColor(Color.parseColor("#E6C15A"))
            setTypeface(typeface, Typeface.BOLD)
            gravity = Gravity.RIGHT
            layoutDirection = View.LAYOUT_DIRECTION_RTL
        }

        val subtitleTv = TextView(this).apply {
            text = item.subtitle
            textSize = 13f
            setTextColor(Color.parseColor("#DCE7E5"))
            gravity = Gravity.RIGHT
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            setPadding(0, 6, 0, 0)
        }

        inner.addView(titleTv)
        inner.addView(subtitleTv)

        if (item.rawResId != null) {
            inner.addView(
                createActionButton("آف لائن آڈیو چلائیں", "#E6C15A", "#0D1B1E") {
                    detailText.text = item.details
                    playRawAudio(item.rawResId, item.title)
                }
            )
        } else if (!item.mp3Url.isNullOrBlank()) {
            inner.addView(
                createActionButton("آن لائن آڈیو چلائیں", "#2E7D32", "#FFFFFF") {
                    detailText.text = item.details
                    playUrlAudio(item.mp3Url, item.title)
                }
            )
        }

        if (!item.externalUrl.isNullOrBlank()) {
            inner.addView(
                createActionButton(item.externalButtonText, "#1F4E5F", "#FFFFFF") {
                    detailText.text = item.details
                    openExternalUrl(item.externalUrl)
                }
            )
        }

        inner.addView(
            createActionButton("تفصیل دیکھیں", "#233D42", "#F5E6B3") {
                detailText.text = item.details
            }
        )

        card.addView(inner)
        return card
    }

    private fun playRawAudio(resId: Int, title: String) {
        try {
            val trackKey = "raw_$resId"
            if (currentTrackKey == trackKey && mediaPlayer != null && isPrepared) {
                if (mediaPlayer!!.isPlaying) {
                    mediaPlayer!!.pause()
                    playerStatusText.text = "موقوف (Paused): $title"
                } else {
                    mediaPlayer!!.start()
                    playerStatusText.text = "چل رہا ہے: $title"
                }
                return
            }

            releasePlayer()

            val mp = MediaPlayer.create(this, resId)
            if (mp == null) {
                Toast.makeText(this, "آڈیو فائل لوڈ نہیں ہو سکی", Toast.LENGTH_SHORT).show()
                playerStatusText.text = "آڈیو لوڈ کرنے میں مسئلہ آیا"
                return
            }

            mediaPlayer = mp
            currentTrackKey = trackKey
            currentAudioTitle = title
            isPrepared = true

            mp.setOnCompletionListener {
                playerStatusText.text = "مکمل ہو گیا: $title"
                btnPlayPause.text = "دوبارہ چلائیں"
            }

            mp.start()
            playerStatusText.text = "چل رہا ہے: $title"
            btnPlayPause.text = "روکیں (Pause)"
        } catch (e: Exception) {
            Toast.makeText(this, "آڈیو چلانے میں ایرر: ${e.message}", Toast.LENGTH_SHORT).show()
            playerStatusText.text = "آڈیو چلانے میں مسئلہ آیا"
        }
    }

    private fun playUrlAudio(url: String, title: String) {
        try {
            val trackKey = "url_$url"
            if (currentTrackKey == trackKey && mediaPlayer != null && isPrepared) {
                if (mediaPlayer!!.isPlaying) {
                    mediaPlayer!!.pause()
                    playerStatusText.text = "موقوف (Paused): $title"
                } else {
                    mediaPlayer!!.start()
                    playerStatusText.text = "چل رہا ہے: $title"
                }
                return
            }

            releasePlayer()

            playerStatusText.text = "آن لائن آڈیو لوڈ ہو رہی ہے: $title"
            isPrepared = false
            currentTrackKey = trackKey
            currentAudioTitle = title

            val mp = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .build()
                )
                setDataSource(url)
                setOnPreparedListener { player ->
                    isPrepared = true
                    player.start()
                    playerStatusText.text = "چل رہا ہے: $title"
                    btnPlayPause.text = "روکیں (Pause)"
                }
                setOnCompletionListener {
                    playerStatusText.text = "مکمل ہو گیا: $title"
                    btnPlayPause.text = "دوبارہ چلائیں"
                }
                setOnErrorListener { _, _, _ ->
                    playerStatusText.text = "آن لائن آڈیو چل نہیں سکی"
                    isPrepared = false
                    true
                }
                prepareAsync()
            }

            mediaPlayer = mp
        } catch (e: Exception) {
            Toast.makeText(this, "آن لائن آڈیو ایرر: ${e.message}", Toast.LENGTH_SHORT).show()
            playerStatusText.text = "آن لائن آڈیو میں مسئلہ آیا"
        }
    }

    private fun togglePlayPause() {
        val mp = mediaPlayer
        if (mp != null && isPrepared) {
            if (mp.isPlaying) {
                mp.pause()
                playerStatusText.text = "موقوف (Paused): $currentAudioTitle"
                btnPlayPause.text = "جاری رکھیں (Resume)"
            } else {
                mp.start()
                playerStatusText.text = "چل رہا ہے: $currentAudioTitle"
                btnPlayPause.text = "روکیں (Pause)"
            }
        } else {
            Toast.makeText(this, "پہلے کسی آڈیو پر کلک کریں", Toast.LENGTH_SHORT).show()
        }
    }

    private fun stopAudio() {
        releasePlayer()
        currentTrackKey = null
        currentAudioTitle = ""
        isPrepared = false
        playerStatusText.text = "آڈیو بند کر دی گئی ہے"
        btnPlayPause.text = "چلائیں / روکیں"
    }

    private fun releasePlayer() {
        try {
            mediaPlayer?.stop()
        } catch (_: Exception) {
        }
        try {
            mediaPlayer?.release()
        } catch (_: Exception) {
        }
        mediaPlayer = null
        isPrepared = false
    }

    private fun openExternalUrl(url: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "لنک نہیں کھل سکا", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showInAppWebView(url: String, heading: String) {
        clearAndSetSectionTitle(heading)

        val webView = WebView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                900
            )
            settings.javaScriptEnabled = true
            webViewClient = WebViewClient()
            loadUrl(url)
        }

        contentContainer.addView(webView)
    }

    override fun onDestroy() {
        releasePlayer()
        super.onDestroy()
    }
}
