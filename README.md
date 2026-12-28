# GRIZLY

Starter project Android berbahasa Indonesia untuk eksperimen Work Profile.

## Build APK via GitHub Actions
1. Unggah semua isi folder ini ke repository GitHub `GRIZLY`, branch `main`.
2. Pastikan folder tersembunyi `.github/workflows` ikut terunggah.
3. Buka tab **Actions** dan pilih **Build GRIZLY APK**.
4. Tekan **Run workflow**. Setelah selesai, unduh artifact **GRIZLY-debug-apk**.
5. Ekstrak ZIP artifact untuk memperoleh `app-debug.apk`.

## Catatan penting
- Minimum Android 10 (API 29).
- Pembuatan Work Profile bergantung pada dukungan Android/OEM dan kebijakan perangkat.
- Setelah provisioning, Android dapat meminta pengaturan/konfirmasi tambahan.
- Aplikasi hanya dapat dipasang ke profil kerja jika perangkat dan kebijakan mengizinkan serta paket aplikasi sudah tersedia.
- Ini adalah starter/MVP, bukan clone Island yang sudah teruji pada semua perangkat. APK debug untuk uji coba.
