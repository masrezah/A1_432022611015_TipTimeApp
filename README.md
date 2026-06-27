# Tip Time — Menghitung Tip Kustom

Aplikasi Android berbasis **Kotlin** dan **Jetpack Compose** untuk menghitung tip berdasarkan jumlah tagihan dan persentase yang dimasukkan pengguna. Hasil diperbarui secara otomatis setiap kali state input berubah.

## Identitas

- **Nama:** Fathan Rezah Ardhiansa
- **NIM:** 432022611015
- **Kelas:** A1
- **Tugas:** Tugas 4 — Menghitung Tip Kustom
- **Nama repository yang disarankan:** `A1_432022611015_TipTimeApp`

## Fitur

- Input jumlah tagihan melalui `OutlinedTextField`.
- Input persentase tip kustom dari 0 sampai 100.
- Perhitungan tip otomatis dan akurat.
- Opsi pembulatan tip menggunakan `Switch`.
- Validasi nilai kosong, nol, negatif, karakter tidak valid, dan persentase di luar rentang.
- Mendukung tanda desimal titik maupun koma.
- Format hasil menggunakan mata uang rupiah.
- Tombol reset untuk mengembalikan state awal.
- UI responsif, dapat di-scroll, dan dibatasi lebar maksimal agar tetap nyaman pada ponsel maupun layar lebar.
- Dukungan mode terang, mode gelap, dan dynamic color.

## Implementasi State

State utama dikelola pada `TipTimeScreen()` menggunakan:

```kotlin
var amountInput by remember { mutableStateOf("") }
var tipInput by remember { mutableStateOf("15") }
var roundUp by remember { mutableStateOf(false) }
```

Konsep **state hoisting** diterapkan dengan memisahkan:

- `TipTimeScreen()` sebagai composable stateful yang memiliki dan memproses state.
- `TipCalculatorContent()` sebagai composable stateless yang menerima nilai serta callback seperti `onAmountChange`, `onTipChange`, dan `onRoundUpChange`.
- `calculateTip()` sebagai fungsi logika bisnis murni yang terpisah dari UI.

## Pemetaan Rubrik

| Kriteria | Bukti Implementasi |
|---|---|
| Fungsionalitas dan logika | `calculateTip()` menghitung `amount × tipPercent / 100`, mendukung pembulatan, serta aman untuk nilai kosong dan tidak valid. |
| Implementasi state | Menggunakan `remember`, `mutableStateOf`, dan state hoisting antara `TipTimeScreen()` dan `TipCalculatorContent()`. |
| Tata letak dan UI | Menggunakan `Scaffold`, `Box`, `Column`, `Row`, `Spacer`, `Card`, `OutlinedTextField`, `Switch`, dan `verticalScroll`. |
| Repository GitHub | Struktur proyek lengkap, `.gitignore`, `.gitattributes`, Gradle Wrapper, README, GitHub Actions, dan beberapa commit representatif. |

## Pengujian

Unit test tersedia pada:

```text
app/src/test/java/com/fathanrezah/tiptime/TipCalculatorTest.kt
```

UI test tersedia pada:

```text
app/src/androidTest/java/com/fathanrezah/tiptime/TipTimeScreenTest.kt
```

Perintah pengujian:

```bash
./gradlew testDebugUnitTest
./gradlew connectedDebugAndroidTest
```

Perintah membuat APK debug:

```bash
./gradlew assembleDebug
```

APK akan tersedia di:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Cara Menjalankan

1. Ekstrak folder proyek.
2. Buka Android Studio.
3. Pilih **Open** dan arahkan ke folder `A1_432022611015_TipTimeApp`.
4. Pastikan Android SDK API 37 dan JDK 17 tersedia.
5. Tunggu proses Gradle Sync selesai.
6. Jalankan aplikasi pada emulator atau perangkat Android.

Konfigurasi proyek menggunakan Android Gradle Plugin 9.2.1, Gradle 9.4.1, Kotlin 2.3.21, dan Compose BOM 2026.06.00.

## Skenario Uji Manual

| Tagihan | Tip | Pembulatan | Hasil yang Diharapkan |
|---:|---:|:---:|---:|
| 100000 | 10% | Tidak | Rp10.000,00 |
| 150000 | 15% | Tidak | Rp22.500,00 |
| 101 | 15% | Ya | Rp16,00 |
| Kosong | 15% | Tidak | Rp0,00 dan aplikasi tidak crash |
| 100000 | 101% | Tidak | Pesan validasi persentase |

## Riwayat Commit

Repository telah disiapkan dengan commit bertahap:

1. `chore: initialize Android Compose project`
2. `feat: implement custom tip calculator with state hoisting`
3. `test: add calculation and Compose UI coverage`
4. `docs: add assignment documentation and submission guide`

## Mengunggah ke GitHub

Buat repository kosong bernama `A1_432022611015_TipTimeApp`, kemudian jalankan:

```bash
git remote add origin https://github.com/masrezah/A1_432022611015_TipTimeApp.git
git branch -M main
git push -u origin main
```


## Referensi

- Google Developer Codelab: Calculate a custom tip
- Android Developers: State and Jetpack Compose
- Android Developers: Jetpack Compose setup and dependencies
