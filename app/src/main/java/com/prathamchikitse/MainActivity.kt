package com.prathamchikitse

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.GridLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Space
import android.widget.TextView
import com.prathamchikitse.data.EmergencyRepository
import com.prathamchikitse.data.HospitalRepository
import com.prathamchikitse.model.Emergency
import com.prathamchikitse.tts.TtsManager

class MainActivity : Activity() {
    private lateinit var ttsManager: TtsManager
    private var showingKannada = true
    private var selectedEmergency: Emergency? = null
    private var selectedStep = 0
    private var screen = Screen.HOME

    private val ink = Color.rgb(16, 18, 20)
    private val muted = Color.rgb(101, 112, 108)
    private val canvas = Color.rgb(247, 248, 246)
    private val line = Color.rgb(222, 228, 225)
    private val brand = Color.rgb(0, 108, 103)
    private val urgent = Color.rgb(255, 111, 0)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = ink
        ttsManager = TtsManager(this)
        showHome()
    }

    override fun onDestroy() {
        ttsManager.shutdown()
        super.onDestroy()
    }

    override fun onBackPressed() {
        when (screen) {
            Screen.DETAIL, Screen.HOSPITALS -> showHome()
            Screen.HOME -> super.onBackPressed()
        }
    }

    private fun showHome() {
        screen = Screen.HOME
        selectedEmergency = null
        selectedStep = 0
        ttsManager.stop()

        val root = vertical(match = true)
        root.setBackgroundColor(canvas)

        val scroll = ScrollView(this)
        val content = vertical()
        content.setPadding(dp(18), dp(18), dp(18), dp(12))
        content.addView(homeHeader())
        content.addView(searchBlock())
        content.addView(quickStats())
        content.addView(sectionLabel("Emergency guides"))

        val grid = GridLayout(this)
        grid.columnCount = 2
        content.addView(grid)

        fun renderGrid(query: String) {
            grid.removeAllViews()
            val normalized = query.trim().lowercase()
            val filtered = EmergencyRepository.emergencies.filter {
                normalized.isEmpty() ||
                    it.nameEnglish.lowercase().contains(normalized) ||
                    it.nameKannada.contains(query.trim())
            }

            if (filtered.isEmpty()) {
                val empty = paragraph("No matching guide found. Try snake, burn, stroke, bleeding, fever, or asthma.")
                empty.gravity = Gravity.CENTER
                grid.addView(empty, GridLayout.LayoutParams().apply {
                    width = -1
                    height = dp(96)
                    columnSpec = GridLayout.spec(0, 2)
                })
                return
            }

            filtered.forEach { emergency ->
                grid.addView(emergencyTile(emergency), GridLayout.LayoutParams().apply {
                    width = 0
                    height = dp(148)
                    columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                    setMargins(0, 0, dp(10), dp(10))
                })
            }
        }

        val search = (content.findViewWithTag<View>("search") as EditText)
        search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                renderGrid(s?.toString().orEmpty())
            }
            override fun afterTextChanged(s: Editable?) = Unit
        })
        renderGrid("")

        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        val footer = LinearLayout(this)
        footer.orientation = LinearLayout.HORIZONTAL
        footer.setPadding(dp(16), dp(10), dp(16), dp(14))
        footer.setBackgroundColor(Color.WHITE)
        footer.addView(primaryButton("Find hospital").apply {
            setOnClickListener { showHospitals() }
        }, LinearLayout.LayoutParams(0, dp(56), 1f))
        footer.addView(Space(this), LinearLayout.LayoutParams(dp(10), 1))
        footer.addView(darkButton("Call 108").apply {
            setOnClickListener { startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:108"))) }
        }, LinearLayout.LayoutParams(0, dp(56), 1f))
        root.addView(footer)

        setContentView(root)
    }

    private fun homeHeader(): View {
        val header = vertical()
        header.background = rounded(ink, dp(22))
        header.setPadding(dp(18), dp(16), dp(18), dp(18))

        val top = LinearLayout(this)
        top.orientation = LinearLayout.HORIZONTAL
        top.gravity = Gravity.CENTER_VERTICAL
        val logo = ImageView(this)
        logo.setImageResource(resources.getIdentifier("ic_app_logo", "drawable", packageName))
        top.addView(logo, LinearLayout.LayoutParams(dp(42), dp(42)))
        top.addView(label("PRATHAM-CHIKITSE", 14f, Color.WHITE, true), LinearLayout.LayoutParams(0, -2, 1f))
        top.addView(pill("OFFLINE", Color.rgb(226, 255, 247), brand))
        header.addView(top)

        val title = label("First aid, fast.", 32f, Color.WHITE, true)
        title.setPadding(0, dp(18), 0, dp(2))
        header.addView(title)
        header.addView(label("Clear action guides for the first critical minutes.", 16f, Color.rgb(213, 220, 218), false))
        header.layoutParams = LinearLayout.LayoutParams(-1, -2).apply { setMargins(0, 0, 0, dp(14)) }
        return header
    }

    private fun searchBlock(): View {
        val search = EditText(this)
        search.tag = "search"
        search.hint = "Search emergency"
        search.textSize = 17f
        search.setSingleLine(true)
        search.setTextColor(ink)
        search.setHintTextColor(muted)
        search.setPadding(dp(18), 0, dp(18), 0)
        search.background = stroked(Color.WHITE, line, dp(16))
        search.layoutParams = LinearLayout.LayoutParams(-1, dp(58)).apply { setMargins(0, 0, 0, dp(12)) }
        return search
    }

    private fun quickStats(): View {
        val row = LinearLayout(this)
        row.orientation = LinearLayout.HORIZONTAL
        row.addView(stat("20", "guides"), LinearLayout.LayoutParams(0, dp(74), 1f))
        row.addView(Space(this), LinearLayout.LayoutParams(dp(10), 1))
        row.addView(stat("KA/EN", "bilingual"), LinearLayout.LayoutParams(0, dp(74), 1f))
        row.addView(Space(this), LinearLayout.LayoutParams(dp(10), 1))
        row.addView(stat("0", "network"), LinearLayout.LayoutParams(0, dp(74), 1f))
        row.layoutParams = LinearLayout.LayoutParams(-1, -2).apply { setMargins(0, 0, 0, dp(18)) }
        return row
    }

    private fun stat(value: String, caption: String): View {
        val box = vertical()
        box.gravity = Gravity.CENTER
        box.background = rounded(Color.WHITE, dp(16))
        box.addView(label(value, 18f, ink, true).apply { gravity = Gravity.CENTER })
        box.addView(label(caption, 12f, muted, false).apply { gravity = Gravity.CENTER })
        return box
    }

    private fun emergencyTile(emergency: Emergency): View {
        val card = vertical()
        card.setPadding(dp(13), dp(13), dp(13), dp(12))
        card.background = stroked(Color.WHITE, line, dp(18))
        card.minimumHeight = dp(120)
        card.contentDescription = "${emergency.nameEnglish}, ${emergency.nameKannada}"
        card.isClickable = true
        card.isFocusable = true
        card.setOnClickListener {
            selectedEmergency = emergency
            selectedStep = 0
            showingKannada = true
            showDetail()
        }

        val icon = TextView(this)
        icon.text = emergency.icon
        icon.textSize = 26f
        icon.gravity = Gravity.CENTER
        icon.background = rounded(withAlpha(emergency.color, 28), dp(14))
        card.addView(icon, LinearLayout.LayoutParams(dp(48), dp(48)))

        card.addView(label(emergency.nameEnglish, 16f, ink, true).apply {
            setPadding(0, dp(10), 0, 0)
            maxLines = 2
        })
        card.addView(label(emergency.nameKannada, 13f, muted, false).apply { maxLines = 1 })
        return card
    }

    private fun showDetail() {
        val emergency = selectedEmergency ?: return
        screen = Screen.DETAIL
        val step = emergency.steps[selectedStep]
        val root = vertical(match = true)
        root.setBackgroundColor(canvas)

        root.addView(topBar(if (showingKannada) emergency.nameKannada else emergency.nameEnglish))

        val scroll = ScrollView(this)
        val content = vertical()
        content.setPadding(dp(18), dp(16), dp(18), dp(18))

        val hero = vertical()
        hero.background = rounded(Color.WHITE, dp(22))
        hero.setPadding(dp(18), dp(18), dp(18), dp(18))
        hero.addView(stepHero(emergency))
        hero.addView(sectionLabel("Step ${selectedStep + 1} of ${emergency.steps.size}"))
        hero.addView(label(if (showingKannada) step.titleKannada else step.titleEnglish, 26f, ink, true))
        hero.addView(paragraph(if (showingKannada) step.bodyKannada else step.bodyEnglish))
        content.addView(hero)

        content.addView(actionCard("Do", brand, if (showingKannada) emergency.dosKannada else emergency.dosEnglish))
        content.addView(actionCard("Avoid", Color.rgb(196, 40, 40), if (showingKannada) emergency.dontsKannada else emergency.dontsEnglish))
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        root.addView(detailFooter(step))
        setContentView(root)
    }

    private fun stepHero(emergency: Emergency): View {
        val row = LinearLayout(this)
        row.orientation = LinearLayout.HORIZONTAL
        row.gravity = Gravity.CENTER_VERTICAL
        val icon = TextView(this)
        icon.text = emergency.icon
        icon.textSize = 42f
        icon.gravity = Gravity.CENTER
        icon.background = rounded(withAlpha(emergency.color, 32), dp(20))
        row.addView(icon, LinearLayout.LayoutParams(dp(76), dp(76)))
        row.addView(Space(this), LinearLayout.LayoutParams(dp(14), 1))
        val info = vertical()
        info.addView(label("Emergency mode", 13f, muted, true))
        info.addView(label(if (showingKannada) emergency.nameKannada else emergency.nameEnglish, 20f, ink, true))
        info.addView(progressDots(emergency.steps.size, selectedStep))
        row.addView(info, LinearLayout.LayoutParams(0, -2, 1f))
        row.layoutParams = LinearLayout.LayoutParams(-1, -2).apply { setMargins(0, 0, 0, dp(10)) }
        return row
    }

    private fun progressDots(total: Int, active: Int): View {
        val row = LinearLayout(this)
        row.orientation = LinearLayout.HORIZONTAL
        row.setPadding(0, dp(8), 0, 0)
        repeat(total) { index ->
            val dot = View(this)
            dot.background = rounded(if (index <= active) brand else line, dp(4))
            row.addView(dot, LinearLayout.LayoutParams(if (index == active) dp(28) else dp(8), dp(8)).apply {
                setMargins(0, 0, dp(6), 0)
            })
        }
        return row
    }

    private fun detailFooter(step: com.prathamchikitse.model.FirstAidStep): View {
        val footer = vertical()
        footer.setPadding(dp(16), dp(10), dp(16), dp(14))
        footer.setBackgroundColor(Color.WHITE)

        footer.addView(darkButton(if (showingKannada) "Listen in Kannada" else "Listen in English").apply {
            setOnClickListener {
                val spoken = if (showingKannada) {
                    "${step.titleKannada}. ${step.bodyKannada}"
                } else {
                    "${step.titleEnglish}. ${step.bodyEnglish}"
                }
                ttsManager.speak(spoken, showingKannada)
            }
        }, LinearLayout.LayoutParams(-1, dp(56)))

        val nav = LinearLayout(this)
        nav.orientation = LinearLayout.HORIZONTAL
        nav.setPadding(0, dp(10), 0, 0)
        nav.addView(secondaryButton(if (showingKannada) "English" else "Kannada").apply {
            setOnClickListener {
                showingKannada = !showingKannada
                showDetail()
            }
        }, LinearLayout.LayoutParams(0, dp(52), 1f))
        nav.addView(Space(this), LinearLayout.LayoutParams(dp(10), 1))
        nav.addView(secondaryButton("Previous").apply {
            isEnabled = selectedStep > 0
            alpha = if (isEnabled) 1f else 0.45f
            setOnClickListener {
                selectedStep--
                showDetail()
            }
        }, LinearLayout.LayoutParams(0, dp(52), 1f))
        nav.addView(Space(this), LinearLayout.LayoutParams(dp(10), 1))
        nav.addView(primaryButton("Next").apply {
            isEnabled = selectedStep < (selectedEmergency?.steps?.lastIndex ?: 0)
            alpha = if (isEnabled) 1f else 0.45f
            setOnClickListener {
                selectedStep++
                showDetail()
            }
        }, LinearLayout.LayoutParams(0, dp(52), 1f))
        footer.addView(nav)
        return footer
    }

    private fun showHospitals() {
        screen = Screen.HOSPITALS
        selectedEmergency = null
        val root = vertical(match = true)
        root.setBackgroundColor(canvas)
        root.addView(topBar("Hospital Finder"))

        val scroll = ScrollView(this)
        val content = vertical()
        content.setPadding(dp(18), dp(16), dp(18), dp(18))
        content.addView(label("Nearby emergency contacts", 28f, ink, true))
        content.addView(paragraph("Offline numbers for ambulance and public care. Calls open in your phone dialer."))

        HospitalRepository.hospitals.forEach { hospital ->
            val card = vertical()
            card.setPadding(dp(16), dp(16), dp(16), dp(16))
            card.background = rounded(Color.WHITE, dp(18))
            card.addView(label(hospital.name, 20f, ink, true))
            card.addView(label(hospital.distanceHint, 13f, brand, true).apply { setPadding(0, dp(4), 0, 0) })
            card.addView(paragraph("${hospital.address}\nPhone: ${hospital.phone}"))
            card.addView(darkButton("Call ${hospital.phone}").apply {
                setOnClickListener {
                    startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:${hospital.phone}")))
                }
            }, LinearLayout.LayoutParams(-1, dp(54)))
            content.addView(card, LinearLayout.LayoutParams(-1, -2).apply { setMargins(0, 0, 0, dp(12)) })
        }
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(root)
    }

    private fun topBar(title: String): View {
        val bar = LinearLayout(this)
        bar.orientation = LinearLayout.HORIZONTAL
        bar.gravity = Gravity.CENTER_VERTICAL
        bar.setPadding(dp(12), 0, dp(16), 0)
        bar.setBackgroundColor(Color.WHITE)

        val back = Button(this)
        back.text = "<"
        back.textSize = 24f
        back.setTextColor(ink)
        back.setAllCaps(false)
        back.background = rounded(Color.TRANSPARENT, dp(12))
        back.contentDescription = "Back"
        back.setOnClickListener { showHome() }
        bar.addView(back, LinearLayout.LayoutParams(dp(48), dp(48)))

        bar.addView(label(title, 18f, ink, true), LinearLayout.LayoutParams(0, -2, 1f))
        return bar.apply { layoutParams = LinearLayout.LayoutParams(-1, dp(58)) }
    }

    private fun actionCard(title: String, color: Int, items: List<String>): View {
        val box = vertical()
        box.setPadding(dp(16), dp(14), dp(16), dp(14))
        box.background = rounded(Color.WHITE, dp(18))
        box.addView(label(title, 18f, color, true))
        items.forEach { box.addView(paragraph("- $it")) }
        box.layoutParams = LinearLayout.LayoutParams(-1, -2).apply { setMargins(0, dp(12), 0, 0) }
        return box
    }

    private fun sectionLabel(text: String): TextView = label(text, 13f, muted, true).apply {
        setPadding(0, dp(10), 0, dp(8))
    }

    private fun pill(text: String, bg: Int, fg: Int): View = label(text, 11f, fg, true).apply {
        gravity = Gravity.CENTER
        setPadding(dp(10), 0, dp(10), 0)
        background = rounded(bg, dp(999))
    }

    private fun primaryButton(text: String): Button = button(text, brand, Color.WHITE)

    private fun darkButton(text: String): Button = button(text, ink, Color.WHITE)

    private fun secondaryButton(text: String): Button = Button(this).apply {
        this.text = text
        textSize = 15f
        typeface = Typeface.DEFAULT_BOLD
        setTextColor(ink)
        setAllCaps(false)
        background = stroked(Color.WHITE, line, dp(14))
        minHeight = dp(48)
    }

    private fun button(text: String, bg: Int, fg: Int): Button = Button(this).apply {
        this.text = text
        textSize = 16f
        typeface = Typeface.DEFAULT_BOLD
        setTextColor(fg)
        setAllCaps(false)
        background = rounded(bg, dp(16))
        minHeight = dp(48)
    }

    private fun label(text: String, size: Float, color: Int, bold: Boolean): TextView = TextView(this).apply {
        this.text = text
        textSize = size
        setTextColor(color)
        includeFontPadding = true
        if (bold) typeface = Typeface.DEFAULT_BOLD
    }

    private fun paragraph(text: String): TextView = label(text, 16f, Color.rgb(57, 66, 63), false).apply {
        setLineSpacing(5f, 1.15f)
        setPadding(0, dp(6), 0, dp(4))
    }

    private fun vertical(match: Boolean = false): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        if (match) layoutParams = LinearLayout.LayoutParams(-1, -1)
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable = GradientDrawable().apply {
        setColor(color)
        cornerRadius = radius.toFloat()
    }

    private fun stroked(color: Int, strokeColor: Int, radius: Int): GradientDrawable = rounded(color, radius).apply {
        setStroke(dp(1), strokeColor)
    }

    private fun withAlpha(color: Int, alpha: Int): Int = Color.argb(
        alpha,
        Color.red(color),
        Color.green(color),
        Color.blue(color)
    )

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    private enum class Screen {
        HOME,
        DETAIL,
        HOSPITALS
    }
}
