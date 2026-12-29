package com.myai.pro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(14, 15, 22)
    private val panel = Color.rgb(29, 31, 43)
    private val accent = Color.rgb(255, 65, 85)
    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun base(title: String, subtitle: String) {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 24, 20, 20)
            setBackgroundColor(bg)
        }
        val heading = TextView(this).apply {
            text = title
            textSize = 27f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
        }
        root.addView(heading)
        root.addView(TextView(this).apply {
            text = subtitle
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(0, 5, 0, 18)
        })
        content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        root.addView(content)
        setContentView(root)
    }

    private fun card(title: String, desc: String, action: (() -> Unit)? = null) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 15, 16, 15)
            setBackgroundColor(panel)
            if (action != null) setOnClickListener { action() }
        }
        box.addView(TextView(this).apply {
            text = title
            textSize = 18f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
        })
        box.addView(TextView(this).apply {
            text = desc
            textSize = 13f
            setTextColor(Color.LTGRAY)
            setPadding(0, 6, 0, 0)
        })
        val lp = LinearLayout.LayoutParams(-1, -2)
        lp.bottomMargin = 12
        content.addView(box, lp)
    }

    private fun button(label: String, action: () -> Unit) {
        val b = Button(this).apply {
            text = label
            setTextColor(Color.WHITE)
            setBackgroundColor(accent)
            setOnClickListener { action() }
        }
        val lp = LinearLayout.LayoutParams(-1, -2)
        lp.bottomMargin = 10
        content.addView(b, lp)
    }

    private fun showHome() {
        base("MY AI PRO", "Free Fire MAX practice companion")
        card("🎯 Aim Trainer", "Practice target tracking and reaction speed.") { showTrainer() }
        card("⚙️ Sensitivity Guide", "Starter settings you can adjust in-game.") { showSensitivity() }
        card("🎮 HUD Tips", "Simple layout tips for comfortable controls.") { showHud() }
        card("ℹ️ About", "Practice helper only. No game modification or cheating.") {
            base("ABOUT", "Safe gaming companion")
            card("Fair play", "This app does not inject into Free Fire MAX, read game memory, show ESP, or automate aiming.")
            button("Back to Home") { showHome() }
        }
    }

    private fun showTrainer() {
        base("AIM TRAINER", "Tap the target button as quickly as you can.")
        var score = 0
        var taps = 0
        val scoreText = TextView(this).apply {
            text = "Hits: 0"
            textSize = 22f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 15, 0, 20)
        }
        content.addView(scoreText)
        val target = Button(this).apply {
            text = "TAP TARGET"
            textSize = 20f
            setTextColor(Color.WHITE)
            setBackgroundColor(accent)
            setOnClickListener {
                score++
                taps++
                text = listOf("NICE!", "GOOD!", "AGAIN!", "🔥").random()
                scoreText.text = "Hits: $score   •   Taps: $taps"
            }
        }
        content.addView(target, LinearLayout.LayoutParams(-1, 150))
        button("Reset score") {
            score = 0; taps = 0; scoreText.text = "Hits: 0   •   Taps: 0"
            target.text = "TAP TARGET"
        }
        button("Back") { showHome() }
    }

    private fun showSensitivity() {
        base("SENSITIVITY GUIDE", "Use these as starting points, then fine-tune in training mode.")
        val settings = listOf(
            "General" to "90–100",
            "Red Dot" to "85–95",
            "2x Scope" to "75–85",
            "4x Scope" to "65–75",
            "Sniper Scope" to "40–55",
            "Free Look" to "70–85"
        )
        settings.forEach { (name, value) -> card(name, value) }
        card("Tip", "If your aim moves past the target, lower sensitivity a little. If it feels slow, raise it gradually.")
        button("Back") { showHome() }
    }

    private fun showHud() {
        base("HUD TIPS", "Comfort and consistency matter more than copying another player's layout.")
        card("Fire button", "Keep it where your thumb can reach without stretching.")
        card("Movement", "Leave enough room around the joystick for smooth movement.")
        card("Practice", "Change one control at a time and test it in training mode.")
        card("Fair play", "Avoid third-party overlays, scripts, macros, ESP, and auto-aim tools.")
        button("Back") { showHome() }
    }
}
