package com.colorcloud.os

import android.app.Activity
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
    private val bg = Color.rgb(7, 12, 25)
    private val panel = Color.rgb(16, 26, 46)
    private val line = Color.rgb(37, 54, 82)
    private val muted = Color.rgb(157, 174, 199)
    private val blue = Color.rgb(47, 145, 255)
    private val white = Color.WHITE
    private lateinit var page: LinearLayout
    private var current = "home"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        window.setSoftInputMode(android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE)
        render("home")
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun label(value: String, size: Float = 14f, color: Int = white, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(Typeface.DEFAULT, Typeface.BOLD)
            setPadding(0, dp(3), 0, dp(3))
        }

    private fun rounded(color: Int, stroke: Int = line): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(17).toFloat()
            setStroke(dp(1), stroke)
        }

    private fun card(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(16), dp(15), dp(16), dp(15))
        background = rounded(panel)
        layoutParams = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(12) }
    }

    private fun gap(h: Int): View = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, dp(h))
    }

    private fun button(caption: String, enabled: Boolean = true, onClick: () -> Unit): Button =
        Button(this).apply {
            text = caption
            isAllCaps = false
            textSize = 13f
            isEnabled = enabled
            setTextColor(if (enabled) white else muted)
            background = rounded(if (enabled) blue else Color.rgb(43, 56, 76), if (enabled) blue else line)
            setPadding(dp(8), dp(2), dp(8), dp(2))
            setOnClickListener { onClick() }
        }

    private fun render(route: String) {
        current = route
        val scroll = ScrollView(this).apply { setBackgroundColor(bg) }
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(22), dp(18), dp(18))
        }
        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        top.addView(label("COLORCLOUD", 21f, white, true), LinearLayout.LayoutParams(0, -2, 1f))
        top.addView(label("OS  /  FULL", 11f, blue, true))
        root.addView(top)
        root.addView(label("Cloud Android management platform", 12f, muted))
        root.addView(gap(18))

        if (route != "home") {
            root.addView(button("‹  Kembali ke dashboard") { render("home") })
            root.addView(gap(12))
        }

        when (route) {
            "home" -> home(root)
            "cloud" -> cloud(root)
            "account" -> account(root)
            "devices" -> devices(root)
            "files" -> files(root)
            "backup" -> backup(root)
            "network" -> network(root)
            "instances" -> instances(root)
            "plugins" -> plugins(root)
            "developer" -> developer(root)
            "admin" -> admin(root)
            "settings" -> settings(root)
            else -> home(root)
        }

        root.addView(gap(12))
        root.addView(label("COLORCLOUD OS • CLOUD-FIRST • BUILD 1.0", 10f, muted).apply { gravity = Gravity.CENTER })
        scroll.addView(root)
        setContentView(scroll)
    }

    private fun section(root: LinearLayout, title: String, subtitle: String) {
        root.addView(label(title, 20f, white, true))
        root.addView(label(subtitle, 12f, muted))
        root.addView(gap(14))
    }

    private fun item(root: LinearLayout, title: String, desc: String, route: String? = null, enabled: Boolean = true) {
        val c = card()
        c.addView(label(title, 15f, white, true))
        c.addView(label(desc, 12f, muted))
        if (route != null) {
            c.addView(gap(7))
            c.addView(button(if (enabled) "Buka modul" else "Belum tersedia", enabled) { render(route) })
        }
        root.addView(c)
    }

    private fun note(root: LinearLayout, title: String, body: String) {
        val c = card()
        c.addView(label(title, 13f, blue, true))
        c.addView(label(body, 12f, muted))
        root.addView(c)
    }

    private fun unavailable(message: String = "Modul ini menunggu koneksi backend dan server.") {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    private fun home(root: LinearLayout) {
        val hero = card()
        hero.addView(label("CLOUD CONTROL CENTER", 10f, blue, true))
        hero.addView(label("Kelola Cloud Phone dari satu aplikasi.", 20f, white, true))
        hero.addView(label("Satu dashboard untuk akun, perangkat, penyimpanan, dan layanan cloud.", 12f, muted))
        hero.addView(gap(8))
        hero.addView(label("SERVER STATUS", 10f, muted, true))
        hero.addView(label("●  Belum dikonfigurasi", 14f, Color.rgb(255, 190, 90), true))
        hero.addView(gap(8))
        hero.addView(button("Lihat Cloud Phone") { render("cloud") })
        root.addView(hero)

        val account = card()
        account.addView(label("AKUN", 15f, white, true))
        account.addView(label("Status: Guest / belum login", 13f, muted))
        account.addView(label("Role: Belum diverifikasi server", 12f, muted))
        account.addView(gap(6))
        account.addView(button("Akun & lisensi") { render("account") })
        root.addView(account)

        section(root, "PUSAT MODUL", "Pilih bagian ColorCloud OS.")
        item(root, "Cloud Phone", "Status server, sesi Android, dan koneksi remote.", "cloud")
        item(root, "Device Manager", "Daftar perangkat virtual dan status sesi.", "devices")
        item(root, "File Manager", "Rancangan ruang file dan transfer cloud.", "files")
        item(root, "Backup & Recovery", "Pencadangan dan pemulihan data.", "backup")
        item(root, "Network Center", "Status koneksi, VPN, proxy, dan diagnostik.", "network")
        item(root, "Multi-Instance", "Pengelolaan beberapa instance Android.", "instances")
        item(root, "Plugin Center", "Ekstensi dan integrasi layanan.", "plugins")
        item(root, "Developer Center", "API, log, dan informasi teknis.", "developer")
        item(root, "Admin Control", "Panel admin dan pengelolaan role.", "admin")
        item(root, "Pengaturan", "Preferensi aplikasi dan informasi versi.", "settings")
        note(root, "CATATAN IMPLEMENTASI", "Antarmuka modul sudah disiapkan. Autentikasi, API, server Android, streaming layar, dan kontrol input belum terhubung. Role tidak dapat dinaikkan dari aplikasi tanpa otorisasi backend.")
    }

    private fun cloud(root: LinearLayout) {
        section(root, "CLOUD PHONE", "Android virtual yang berjalan pada server jarak jauh.")
        note(root, "STATUS", "Tidak ada server Cloud Phone yang dikonfigurasi.")
        item(root, "Mulai sesi", "Membuat atau menyalakan instance Android setelah akun dan server tersedia.", enabled = false)
        item(root, "Layar remote", "Streaming tampilan Android dan meneruskan input sentuh.", enabled = false)
        item(root, "Koneksi sesi", "Informasi endpoint, kualitas koneksi, dan status sesi.", enabled = false)
        item(root, "Hentikan sesi", "Mematikan instance dengan prosedur aman.", enabled = false)
        note(root, "ARSITEKTUR", "Aplikasi Android berfungsi sebagai client. Proses Android virtual harus dijalankan pada host/server yang kompatibel; APK ini tidak menjalankan VM cloud sendiri.")
    }

    private fun account(root: LinearLayout) {
        section(root, "AKUN & LISENSI", "Identitas, langganan, dan hak akses.")
        item(root, "Masuk / daftar", "Form autentikasi akan memakai HTTPS dan penyimpanan token yang aman.", enabled = false)
        item(root, "Profil pengguna", "Nama akun, email, status, dan perangkat terhubung.", enabled = false)
        item(root, "Lisensi & paket", "Informasi paket Free, Reseller, atau Admin sesuai data server.", enabled = false)
        note(root, "ATURAN ROLE", "Free tidak mendapat sesi Cloud Phone. Reseller hanya mengelola akses pelanggan yang diizinkan. Admin dapat mengelola role melalui backend dengan audit log.")
    }

    private fun devices(root: LinearLayout) {
        section(root, "DEVICE MANAGER", "Pengelolaan perangkat virtual pada akun.")
        item(root, "Daftar perangkat", "Daftar instance, nama perangkat, Android image, dan status.", enabled = false)
        item(root, "Detail perangkat", "Informasi CPU, RAM, storage, uptime, dan region.", enabled = false)
        item(root, "Aksi perangkat", "Start, stop, restart, dan penghapusan sesuai izin.", enabled = false)
    }

    private fun files(root: LinearLayout) {
        section(root, "FILE MANAGER", "Ruang penyimpanan untuk file milik pengguna.")
        item(root, "Penyimpanan cloud", "Daftar file dan folder dari object storage.", enabled = false)
        item(root, "Upload & download", "Transfer file dengan batas ukuran dan pemeriksaan keamanan.", enabled = false)
        item(root, "Transfer ke perangkat", "Kirim file ke instance Android aktif.", enabled = false)
        note(root, "PRIVASI", "Akses file harus dibatasi per akun dan diverifikasi backend.")
    }

    private fun backup(root: LinearLayout) {
        section(root, "BACKUP & RECOVERY", "Perlindungan data instance.")
        item(root, "Backup manual", "Buat snapshot ketika server mendukung snapshot.", enabled = false)
        item(root, "Auto backup", "Jadwal pencadangan dan retensi sesuai paket.", enabled = false)
        item(root, "Riwayat backup", "Waktu, ukuran, status, dan lokasi penyimpanan.", enabled = false)
        item(root, "Pemulihan", "Pulihkan snapshot setelah verifikasi dan konfirmasi.", enabled = false)
    }

    private fun network(root: LinearLayout) {
        section(root, "NETWORK CENTER", "Informasi koneksi antara aplikasi dan layanan.")
        item(root, "Status koneksi", "Latency, packet loss, dan status endpoint.", enabled = false)
        item(root, "VPN & Proxy", "Konfigurasi hanya jika didukung provider cloud.", enabled = false)
        item(root, "Network logs", "Riwayat diagnostik koneksi yang tidak memuat rahasia.", enabled = false)
    }

    private fun instances(root: LinearLayout) {
        section(root, "MULTI-INSTANCE", "Beberapa Android virtual berdasarkan kapasitas dan paket.")
        item(root, "Daftar instance", "Melihat instance aktif dan nonaktif.", enabled = false)
        item(root, "Buat instance", "Provisioning sesuai kuota CPU, RAM, dan storage.", enabled = false)
        item(root, "Kuota penggunaan", "Batas instance ditentukan paket dan kapasitas server.", enabled = false)
        note(root, "PENTING", "Jumlah instance tidak bisa ditentukan hanya dari APK; bergantung pada kapasitas host dan biaya server.")
    }

    private fun plugins(root: LinearLayout) {
        section(root, "PLUGIN CENTER", "Ekstensi resmi untuk layanan ColorCloud.")
        item(root, "Katalog plugin", "Daftar plugin yang ditandatangani dan diizinkan.", enabled = false)
        item(root, "Plugin terpasang", "Versi, izin, status, dan pembaruan.", enabled = false)
        note(root, "KEAMANAN", "Plugin harus diverifikasi, dibatasi izinnya, dan tidak boleh menjalankan kode tak tepercaya.")
    }

    private fun developer(root: LinearLayout) {
        section(root, "DEVELOPER CENTER", "Informasi teknis dan integrasi.")
        item(root, "API reference", "Dokumentasi endpoint dan skema autentikasi.", enabled = false)
        item(root, "Application logs", "Log aplikasi yang telah menyamarkan token dan data pribadi.", enabled = false)
        item(root, "Diagnostics", "Versi client, status jaringan, dan hasil pemeriksaan.", enabled = false)
        item(root, "Build information", "Package: com.colorcloud.os • Version: 1.0", enabled = false)
    }

    private fun admin(root: LinearLayout) {
        section(root, "ADMIN CONTROL", "Panel operasional khusus Admin yang diverifikasi backend.")
        item(root, "User management", "Cari akun dan lihat status pengguna.", enabled = false)
        item(root, "Role management", "Promosi role hanya melalui endpoint admin yang tervalidasi.", enabled = false)
        item(root, "Server management", "Status host, kapasitas, region, dan pemeliharaan.", enabled = false)
        item(root, "Audit & security", "Catatan perubahan role, login, dan tindakan sensitif.", enabled = false)
        note(root, "AKSES ADMIN", "Semua fungsi admin terkunci sampai backend memverifikasi identitas dan role. Aplikasi tidak menyediakan tombol untuk mengubah role sendiri.")
    }

    private fun settings(root: LinearLayout) {
        section(root, "PENGATURAN", "Preferensi aplikasi.")
        item(root, "Tampilan", "Tema gelap ColorCloud OS.")
        item(root, "Bahasa", "Dukungan multi-bahasa direncanakan.")
        item(root, "Notifikasi", "Pemberitahuan sesi dan status layanan akan tersedia setelah backend terhubung.")
        item(root, "Tentang", "ColorCloud OS • com.colorcloud.os • versi 1.0")
        item(root, "Bantuan", "Panduan penggunaan dan dukungan layanan.")
    }

    override fun onBackPressed() {
        if (current != "home") render("home") else super.onBackPressed()
    }
}
