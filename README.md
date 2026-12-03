# LaporKampus — Latihan Pengembangan Aplikasi Mobile (KMP)

**Nama:** Hafidz Haqiqi  
**NIM:** 124140016

Proyek latihan Kotlin Multiplatform & Compose Multiplatform (Android, iOS, Desktop JVM) untuk mata kuliah Pengembangan Aplikasi Mobile.

## Ringkasan Progres
- **Pertemuan 1:** Setup KMP (`commonMain`, `androidMain`, `iosMain`, `jvmMain` Desktop) dan `expect`/`actual` `getPlatform()`.
- **Pertemuan 2:**
  - `commonMain/model`: `Laporan`, `StatusLaporan` (`Baru`, `Diproses`, `Selesai`, `Ditolak`), `label()`, `ringkas()`, `adaFoto()`, `NetworkResult`.
  - `commonMain/data`: Coroutines (`ambilLaporan`, `ambilRiwayat`, `muatDetail` dengan `Dispatchers.IO`), Flow (`pantauStatus`, `Sumber<T>`, `SumberLaporanPalsu`, `muatAman`).
- **Pertemuan 3:**
  - `commonMain/ui`: `SapaanPelapor`, `TombolAksi`, `LayarDaftar`, `BarisLokasi`, `LabelStatus`, `FotoLaporan`, `KartuLaporan`, `DaftarLaporan` (`LazyColumn`), `LayarUtama` (`Scaffold` + FAB), `ulangi()`.
- **Pertemuan 4:**
  - `commonMain/ui`: `FormLaporan`, `KolomTeks` stateless, `FormLaporanUiState` (`bisaKirim`), `FormLaporanViewModel`, `FormLaporanScreen`.
  - `commonMain/data`: `PenyimpananLaporan`.
- **Pertemuan 5:**
  - `commonMain/nav`: `Rute.kt` (`@Serializable`), `Tab.kt`, `PindahTab.kt` (`popUpTo` + `saveState` + `launchSingleTop` + `restoreState`).
  - `commonMain/ui`: `DetailUiState`, `DetailViewModel` (`stateIn`), `LayarDetail` (3 keadaan + update status reaktif), `FormLaporanScreen` dengan `LaunchedEffect` + `selesai`, dan `NavHost` + `NavigationBar` di `App.kt`.

## Peta Navigasi LaporKampus
```text
[Tab Beranda: RuteBeranda (Daftar Laporan)]
   ├── ketuk kartu (bawa id: Int) ──► [RuteDetail(id)] ── Kembali ──► [RuteBeranda]
   └── tombol FAB (+) ──────────────► [RuteForm] ── selesai kirim ──► [RuteBeranda]

[NavigationBar 3 Tab (pindahTab: popUpTo + saveState + launchSingleTop + restoreState)]
   ├── Beranda (RuteBeranda)
   ├── Asisten (RuteAsisten)
   └── Profil  (RuteProfil)
```

## Tangkapan Layar

### LayarUtama (Scaffold + LazyColumn)
![LayarUtama](screenshots/screenshot_layar_utama.png)

### LayarDaftar (`spacedBy`, `SpaceBetween`, `Center`)
| `spacedBy(12.dp)` | `SpaceBetween` | `Center` |
|---|---|---|
| ![spacedBy](screenshots/screenshot_layar_daftar_spacedby.png) | ![SpaceBetween](screenshots/screenshot_layar_daftar_spacebetween.png) | ![Center](screenshots/screenshot_layar_daftar_center.png) |

### Bukti Urutan Modifier (`padding(16.dp).background(...).padding(8.dp)`)
![Modifier](screenshots/screenshot_modifier.png)

## Cara Menjalankan
- **Desktop:** `./gradlew :shared:run`
- **Android:** `./gradlew :androidApp:assembleDebug`
