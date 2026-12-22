package com.colorcloud.os

import android.app.Activity
import android.app.AlertDialog
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = Color.rgb(8, 14, 28)
    private val panel = Color.rgb(17, 27, 47)
    private val muted = Color.rgb(158, 174, 199)
    private val accent = Color.rgb(64, 160, 255)
    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        window.decorView.systemUiVisibility = 0
        showHome()
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    private fun text(value: String, size: Float, color: Int, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
            setPadding(0, dp(4), 0, dp(4))
        }

    private fun card(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(18), dp(16), dp(18), dp(16))
        background = GradientDrawable().apply {
            setColor(panel)
            cornerRadius = dp(18).toFloat()
            setStroke(dp(1), Color.rgb(34, 51, 78))
        }
        layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply { bottomMargin = dp(14) }
    }

    private fun action(label: String, enabled: Boolean = true, onTap: () -> Unit): Button =
        Button(this).apply {
            text = label
            isAllCaps = false
            textSize = 14f
            isEnabled = enabled
            setTextColor(if (enabled) Color.WHITE else muted)
            background = GradientDrawable().apply {
                setColor(if (enabled) accent else Color.rgb(48, 62, 83))
                cornerRadius = dp(12).toFloat()
            }
            setPadding(dp(12), dp(4), dp(12), dp(4))
            setOnClickListener { onTap() }
        }

    private fun showHome() {
        val scroll = ScrollView(this).apply { setBackgroundColor(bg) }
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(28), dp(20), dp(24))
        }

        val brandRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        val brand = text("COLORCLOUD", 23f, Color.WHITE, true)
        brandRow.addView(brand, LinearLayout.LayoutParams(0, -2, 1f))
        brandRow.addView(text("OS  •  1.0", 12f, accent, true))
        page.addView(brandRow)
        page.addView(text("Cloud Android, managed simply.", 14f, muted))
        page.addView(space(18))

        val welcome = card()
        welcome.addView(text("CLOUD CONTROL CENTER", 11f, accent, true))
        welcome.addView(text("Semua perangkat virtual dalam satu tempat.", 19f, Color.WHITE, true))
        welcome.addView(text("Kelola akses Cloud Phone, akun, dan layanan dari dashboard ColorCloud OS.", 13f, muted))
        page.addView(welcome)

        val cloud = card()
        cloud.addView(text("CLOUD PHONE", 17f, Color.WHITE, true))
        cloud.addView(text("Android virtual berjalan di server dan diakses melalui koneksi internet.", 13f, muted))
        cloud.addView(space(8))
        cloud.addView(text("STATUS LAYANAN", 10f, muted, true))
        cloud.addView(text("Belum terhubung ke server", 14f, Color.rgb(255, 190, 90), true))
        cloud.addView(space(8))
        cloud.addView(action("Hubungkan Cloud Phone", false) { })
        cloud.addView(text("Akses akan aktif setelah login, verifikasi role, dan server Cloud Phone dikonfigurasi.", 11f, muted))
        page.addView(cloud)

        val account = card()
        account.addView(text("AKUN & AKSES", 16f, Color.WHITE, true))
        account.addView(text("Role saat ini: Belum login", 14f, Color.WHITE, true))
        account.addView(text("Free: dashboard dan layanan gratis. Reseller: akses pelanggan sesuai izin. Admin: pengelolaan penuh.", 12f, muted))
        account.addView(space(8))
        account.addView(action("Pengaturan akun", false) { })
        page.addView(account)

        val tools = card()
        tools.addView(text("PUSAT KONTROL", 16f, Color.WHITE, true))
        addTool(tools, "Manajemen perangkat", "Daftar sesi dan perangkat Cloud Phone.")
        addTool(tools, "File & transfer", "Ruang file untuk data yang diizinkan.")
        addTool(tools, "Backup & pemulihan", "Rencana pencadangan data cloud.")
        addTool(tools, "Multi-instance", "Beberapa instance sesuai kapasitas server.")
        addTool(tools, "Plugin & developer", "Ekstensi dan informasi teknis layanan.")
        page.addView(tools)

        val notice = card()
        notice.addView(text("STATUS PENGEMBANGAN", 12f, accent, true))
        notice.addView(text("Ini adalah dashboard aplikasi tahap awal. Login, backend, server Android, streaming layar, dan kontrol jarak jauh belum diintegrasikan.", 12f, muted))
        page.addView(notice)

        page.addView(text("COLORCLOUD OS  •  CLOUD-FIRST", 10f, muted).apply {
            gravity = Gravity.CENTER
            setPadding(0, dp(8), 0, dp(8))
        })
        scroll.addView(page)
        setContentView(scroll)
    }

    private fun addTool(parent: LinearLayout, title: String, detail: String) {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(9), 0, dp(9))
        }
        row.addView(text(title, 14f, Color.WHITE, true))
        row.addView(text(detail, 12f, muted))
        parent.addView(row)
        val divider = View(this).apply {
            setBackgroundColor(Color.rgb(38, 53, 77))
            layoutParams = LinearLayout.LayoutParams(-1, dp(1))
        }
        parent.addView(divider)
    }

    private fun space(height: Int): View = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, dp(height))
    }
}
