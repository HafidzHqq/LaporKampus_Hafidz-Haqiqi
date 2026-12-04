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
- **Pertemuan 6:**
  - `commonMain/data`: `StatusHttp.kt` (`artiStatus` dengan cabang `3xx`), `LaporanDto.kt` (`LaporanDto`, `LaporanBaruDto`, `keLaporan()`), `Jaringan.kt` (`buatClient()` dengan `ContentNegotiation`, `ignoreUnknownKeys = true`, `HttpTimeout` 10 detik, `expectSuccess = true`), `LaporanApi.kt` (`GET` & `POST`), `Pesan.kt` (`pesanUntuk`), `Sumber.kt` (`semua`, `ambil`, `pantau`, `kirim`), dan `SumberLaporanJaringan.kt`.
  - `commonMain/ui`: `DaftarUiState` (`sealed interface`: `Memuat`, `Berhasil`, `Gagal`), `DaftarViewModel`, `DaftarScreen` + `PesanGagal` ("Coba lagi"), dan `FormLaporanViewModel` yang memanggil `sumber.kirim`.
  - Konfigurasi engine Ktor per platform (`OkHttp` di `androidMain`, `Darwin` di `iosMain`, `CIO` di `jvmMain`) dan izin `android.permission.INTERNET` di `AndroidManifest.xml`.
- **Pertemuan 7:**
  - SQLDelight (`LaporKampusDb` di `id.ac.itera.laporkampus.db`): `Laporan.sq` (`semua`, `byId`, `simpan`, `hapusSemua`) dan `Draf.sq` (`simpanDraf`, `ambilDraf`, `hapusDraf`).
  - `DriverFactory` (`expect`/`actual` untuk Android, iOS, dan Desktop JVM).
  - `Pemetaan.kt` (`LaporanEntity.keLaporan()`), `SumberLaporanOffline.kt` (`pantauSemua` dengan `asFlow().mapToList`, `segarkan` dalam `db.transaction`), `DaftarViewModel` & `DaftarScreen` (offline-first dengan banner pesan offline + tombol `Coba lagi`), serta `FormLaporanViewModel` (auto-save draf dengan `debounce(500)` dan `hapusDraf()` saat terkirim).
- **Pertemuan 8:**
  - `commonMain/platform` & `commonMain/domain`: `PenyediaLokasi` (`Koordinat`), `gedungTerdekat()`, `Pemberitahu` + `PemberitahuPalsu`, dan `expect fun rememberAmbilFoto`.
  - `androidMain`, `iosMain`, `jvmMain`: `actual fun rememberAmbilFoto` per platform, `TombolFoto` + `bukaPengaturan` (`Settings.ACTION_APPLICATION_DETAILS_SETTINGS`), izin `CAMERA` & `VIBRATE` di `AndroidManifest.xml`, serta `NSCameraUsageDescription` di `Info.plist`.
- **Pertemuan 9:**
  - `commonMain/ai`: `Pilihan.kt` (`KATEGORI`, `GEDUNG`, `URGENSI`), `Prompt.kt` (`susunPrompt`), `Skema.kt` (`Skema`, `SKEMA_SARAN`), `SaranLaporan.kt`, `GeminiDto.kt`, `AsistenLaporan.kt` (`AsistenPalsu`, `AsistenGagal`), dan `AsistenGemini.kt` (`generateContent` dengan structured output JSON).
  - `commonMain/ui`: `AsistenUiState` (`Kosong`, `Memuat`, `Saran`, `Gagal`), `AsistenViewModel`, `KartuSaran`, `AsistenScreen`, serta integrasi `terapkanSaran` ke `FormLaporanViewModel` (tetap bisa diubah manual sebelum menekan `Kirim`).
  - `GEMINI_API_KEY` dibaca dari `local.properties` lewat `BuildConfig` di Android dan `System.getenv("GEMINI_API_KEY")` di Desktop tanpa masuk ke riwayat Git.
- **Pertemuan 10:**
  - `commonMain/di`: `ModulAplikasi.kt` (`buatDataModule`, `dataModule`, `uiModule`), serta integrasi `KoinApplication` di `App.kt` dan `koinViewModel()` di `FormLaporanScreen`, `DaftarScreen`, `AsistenScreen`, dan `RuteDetail`.
  - `commonTest`: `SumberUji` (`data/SumberUji.kt`), `FormLaporanUiStateTest` (4 test), `FormLaporanViewModelTest` (3 test), `AsistenViewModelTest` (3 test), `FormLaporanUiTest` (`runComposeUiTest`), dan `ModulAplikasiTest` (`KoinTest` + `stopKoin()`).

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
- **Unit Test & UI Test:** `./gradlew :shared:jvmTest`
