# Proyek 6 — Sistem Instrumentasi Virtual 

Sistem Instrumentasi Virtual (Proyek 6, Tugas Besar PBO) berbasis terminal.
Simulasi osiloskop digital sederhana yang menampilkan sinyal, filter, dan
parameter sinyal sebagai teks di CLI.

## Cara menjalankan (W/Neatbeans)
1. Ekstrak ZIP.
2. NetBeans → File → Open Project.
3. Pilih folder yang berisi `pom.xml`.
4. Pastikan JDK 17+.
5. Klik kanan project → Run.

## Cara menjalankan (tanpa NetBeans)
1. Pasang Java JDK/JRE versi 17 atau lebih baru.
2. Unduh file .jar dari halaman Releases.
3. Buka terminal di folder file tersebut, lalu jalankan:
   java -jar proyek6-instrumentasi-sederhana-1.0.jar

## Fitur dasar
- Generator sinus, kotak, segitiga.
- Simulasi sampling ADC.
- Filter low-pass dan high-pass sederhana.
- Perhitungan RMS.
- Amplitudo dan frekuensi gelombang dapat diubah dari menu 7 (ada pengecekan nilai harus > 0).
- Perhitungan parameter sinyal: tegangan maksimum, minimum, peak to peak, rata-rata (DC), RMS, crest factor, dan periode.
- Grafik teks sederhana.
- Dua kanal probe.
- Memasang dan melepas probe.

## Pemetaan OOP
- Abstraction: `BentukGelombang` (abstract class) dan `FilterSinyal` (interface).
- Inheritance: tiga kelas gelombang mewarisi `BentukGelombang`.
- Polymorphism: array `BentukGelombang[]` di menu 4.
- Encapsulation: atribut kelas dibuat `private`.
- Composition: `OsiloskopDigital` membuat `ModulADC` dan `TimebaseUnit`.
- Aggregation: probe dibuat di `Main`, lalu dimasukkan ke `OsiloskopDigital`.
- Setter pada `BentukGelombang` (`setAmplitudo`, `setFrekuensi`) menjaga nilai tetap valid.
- `AnalisisSinyal` khusus menghitung parameter dari data sampel (satu kelas, satu tugas).
- Association: `KanalProbe` menyimpan sumber gelombang dan filter.

## Catatan
Ini simulator dasar untuk demonstrasi konsep PBO, bukan alat ukur fisik. Modul ADC disederhanakan sebagai pengambilan sampel tanpa model kuantisasi resolusi bit. Filter adalah model IIR sederhana untuk pembelajaran. Saat menampilkan sinyal, durasi tampilan otomatis diatur 1 periode gelombang (1/frekuensi) dengan 20 sampel, sehingga grafik tetap 1 gelombang penuh berapa pun frekuensinya. Nilai RMS gelombang segitiga hasil sampling sedikit berbeda dari rumus teori karena hanya 20 sampel. Untuk pengembangan berikutnya, dapat ditambahkan pengaturan sampling rate, resolusi ADC, dan frekuensi cutoff.

## Developer
Nama anggota kelompok:

1. Nurmazidah | H1H025007
2. Bhanu Rouf Setyawan | H1H025011
3. Rizki Rio Chandrawintana | H1H025031
<br>
Mata kuliah TK243004 - Pemrograman Berorientasi Objek, Teknik Komputer, Universitas Jenderal Soedirman.
