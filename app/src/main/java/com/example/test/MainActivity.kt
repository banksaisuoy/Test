package com.example.test

import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.animation.OvershootInterpolator
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val greetingText = findViewById<TextView>(R.id.greeting_text)
        val actionButton = findViewById<Button>(R.id.action_button)
        val glassCard = findViewById<com.google.android.material.card.MaterialCardView>(R.id.glass_card)

        actionButton.setOnClickListener {
            // Text change
            greetingText.text = "Hello, Interactive World!"

            // Micro-animation for visual excellence
            val scaleX = ObjectAnimator.ofFloat(glassCard, "scaleX", 0.95f, 1f)
            val scaleY = ObjectAnimator.ofFloat(glassCard, "scaleY", 0.95f, 1f)

            scaleX.duration = 300
            scaleY.duration = 300
            scaleX.interpolator = OvershootInterpolator()
            scaleY.interpolator = OvershootInterpolator()

            scaleX.start()
            scaleY.start()
        }
    }
}
