# ColorCloud OS

**ColorCloud OS** adalah proyek aplikasi Android all-in-one untuk menggabungkan konsep Local Virtual Phone dan Cloud Phone dalam satu aplikasi.

## Pembagian akses
- **Free:** akses fitur Local Virtual Phone.
- **Reseller:** akses Cloud Phone sesuai izin akun.
- **Admin:** pengelolaan akun, role, lisensi, dan layanan Cloud Phone.

Perubahan role harus divalidasi oleh backend. Antarmuka aplikasi saja bukan sistem keamanan.

## Modul yang direncanakan
- Virtual Device Manager
- File Manager
- Plugin Center
- Developer Center
- Backup & Recovery
- License Management
- Multi-Instance
- Network Tools
- Admin dan Reseller Dashboard

## Status saat ini
Versi awal berisi kerangka proyek Android, layar dashboard prototipe, dan workflow GitHub Actions untuk membangun APK debug.

**Penting:** mesin virtual Android lokal dan server Cloud Phone belum terintegrasi. Fitur yang tercantum di atas masih merupakan rancangan/modul yang akan dikembangkan, bukan fitur yang sudah berfungsi penuh.

## Build
Push ke branch `main atau jalankan workflow **Build Android APK** secara manual melalui tab Actions. Jika build berhasil, APK debug tersedia sebagai artifact bernama `ColorCloudOS-debug`.

Package: `com.colorcloud.os`
