
package com.cyberdragontek.launcher

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(5, 12, 25)
        window.navigationBarColor = Color.rgb(5, 12, 25)

        val screen = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 24, 24, 24)
            setBackgroundColor(Color.rgb(5, 12, 25))
        }

        val brand = TextView(this).apply {
            text = "CYBER DRAGON TEK"
            textSize = 25f
            setTextColor(Color.rgb(0, 220, 255))
            gravity = Gravity.CENTER
        }

        val clock = TextView(this).apply {
            text = SimpleDateFormat(
                "h:mm a", Locale.getDefault()
            ).format(Date())
            textSize = 48f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val welcome = TextView(this).apply {
            text = "YOUR WORLD. YOUR TECHNOLOGY."
            textSize = 13f
            setTextColor(Color.rgb(80, 230, 180))
            gravity = Gravity.CENTER
        }

        screen.addView(brand)
        screen.addView(clock)
        screen.addView(welcome)

        setContentView(screen)
    }
}
