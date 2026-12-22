package com.colorcloud.os

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(8, 14, 28)
        window.navigationBarColor = Color.rgb(8, 14, 28)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(24, 48, 24, 24)
            setBackgroundColor(Color.rgb(8, 14, 28))
        }

        fun label(text: String, size: Float, color: Int, bold: Boolean = false) =
            TextView(this).apply {
                this.text = text
                textSize = size
                setTextColor(color)
                if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
                setPadding(0, 10, 0, 10)
            }

        root.addView(label("COLORCLOUD OS", 28f, Color.WHITE, true))
        root.addView(label("Virtual phone platform", 15f, Color.LTGRAY))
        root.addView(label("LOCAL VIRTUAL PHONE", 18f, Color.WHITE, true))
        root.addView(label("Local virtual environment — prototype screen", 14f, Color.LTGRAY))
        root.addView(label("CLOUD PHONE", 18f, Color.WHITE, true))
        root.addView(label("Cloud access is reserved for Admin and Reseller accounts.", 14f, Color.LTGRAY))
        root.addView(label("TOOLS", 18f, Color.WHITE, true))
        root.addView(label("Device Manager  •  File Manager  •  Plugins\nBackup & Recovery  •  Network Tools\nMulti-Instance  •  Developer Center", 14f, Color.LTGRAY))
        root.addView(label("Prototype 0.1.0 — virtual Android engine and cloud backend are not connected yet.", 12f, Color.rgb(255, 190, 90)))
        setContentView(root)
    }
}
