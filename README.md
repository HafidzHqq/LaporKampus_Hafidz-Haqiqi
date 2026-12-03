# LaporKampus — Latihan Pengembangan Aplikasi Mobile (KMP)

**Nama:** Hafidz Haqiqi  
**NIM:** 124140016

Proyek latihan Kotlin Multiplatform & Compose Multiplatform (Android, iOS, Desktop JVM) untuk mata kuliah Pengembangan Aplikasi Mobile.

## Ringkasan Progres
- **Pertemuan 1:** Setup KMP (`commonMain`, `androidMain`, `iosMain`, `jvmMain` Desktop) dan `expect`/`actual` `getPlatform()`.
- **Pertemuan 2:**
  - `commonMain/model`: `Laporan`, `StatusLaporan` (`Baru`, `Diproses`, `Selesai`, `Ditolak`), `label()`, `ringkas()`, `adaFoto()`, `NetworkResult`.
  - `commonMain/data`: Coroutines (`ambilLaporan`, `ambilRiwayat` `delay(1500)`, `muatDetail` dengan `Dispatchers.IO`), Flow (`pantauStatus`, `Sumber<T>`, `SumberLaporanPalsu`, `muatAman`).

## Cara Menjalankan
- **Desktop:** `./gradlew :shared:run`
- **Android:** `./gradlew :androidApp:assembleDebug`
