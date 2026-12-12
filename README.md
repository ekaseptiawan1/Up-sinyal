# Up Sinyal

Aplikasi Android sederhana untuk memantau kualitas koneksi Wi-Fi.

## Fitur
- Membaca perkiraan tingkat sinyal Wi-Fi (RSSI).
- Menampilkan frekuensi dan link speed yang dilaporkan perangkat.
- Menampilkan status apakah perangkat sedang terhubung ke Wi-Fi.
- Tips penempatan router dan pemilihan pita 2,4/5 GHz.

## Batasan
Aplikasi Android biasa tidak dapat memperkuat pancaran radio Wi-Fi atau menaikkan kecepatan paket internet dari ISP. Aplikasi ini membantu memantau koneksi dan memberi saran, bukan menggantikan router atau repeater.

## Build APK
Setiap push ke branch `main` akan menjalankan GitHub Actions. Buka tab **Actions**, pilih workflow **Build Android APK**, lalu unduh artifact **Up-Sinyal-debug** setelah build sukses.

## Persyaratan
- Android 8.0 (API 26) atau lebih baru.
- JDK 17 dan Gradle untuk build lokal.
