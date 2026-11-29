# 2609076006_AudreyaHasnur_ProjectUTS_AnalisisKonsumsiEnergiPeralatanRumahTangga
Program Analisis Konsumsi Energi Peralatan Rumah Tangga Berbasis Menu

# Studi Kasus

Studi kasus ini memakai data peralatan satu rumah tangga untuk melihat hasil program dan membandingkannya dengan hitungan manual.

Keluarga Rezky ingin tahu penyebab tagihan listriknya besar. Mereka mencatat peralatan yang dipakai setiap hari dan memakai tarif awal program, yaitu Rp 1.444,70 per kWh.

Data masukan:

| No | Peralatan         | Daya (W) | Pemakaian (jam/hari) | Energi (kWh/hari) |
|----|-------------------|---------:|---------------------:|------------------:|
| 1  | Kulkas            |      150 |                   24 |             3,600 |
| 2  | AC 1 PK           |      800 |                    8 |             6,400 |
| 3  | Lampu LED (total) |       60 |                   10 |             0,600 |
| 4  | TV                |      100 |                    5 |             0,500 |
| 5  | Mesin cuci        |      350 |                    1 |             0,350 |
| 6  | Kipas angin       |       50 |                    6 |             0,300 |
| 7  | Rice cooker       |      400 |                    3 |             1,200 |
| 8  | Laptop            |       65 |                    6 |             0,390 |

Perhitungan manual:

- Total energi harian = 3,6 + 6,4 + 0,6 + 0,5 + 0,35 + 0,3 + 1,2 + 0,39 = 13,34 kWh
- Total energi bulanan = 13,34 × 30 = 400,2 kWh
- Biaya bulanan = 400,2 × 1.444,70 = Rp 578.168,94
- Kategori: 400,2 kWh lebih dari 300 kWh, jadi tinggi
- Alat terboros: AC 1 PK, yaitu 6,4 / 13,34 × 100% = 48,0% dari total

Keluaran program yang diharapkan:

```
========== HASIL ANALISIS ==========
Jumlah peralatan     : 8 unit
Total energi harian  : 13.340 kWh
Total energi bulanan : 400.20 kWh (30 hari)
Tarif listrik        : Rp 1,444.70 / kWh
Estimasi biaya/bulan : Rp 578,168.94
Kategori konsumsi    : TINGGI
Paling boros         : AC 1 PK (6.400 kWh/hari, 48.0% dari total)
====================================
Saran: kurangi jam pemakaian AC 1 PK atau gunakan perangkat hemat energi.
```
Kalau pemakaian AC dikurangi dari 8 menjadi 6 jam per hari, energi AC turun menjadi 4,8 kWh per hari. Total bulanan menjadi 352,2 kWh dan biaya menjadi Rp 508.823,34, atau hemat Rp 69.345,60 per bulan. Kategorinya masih tinggi karena masih di atas 300 kWh.

Dari kasus ini terlihat bahwa AC dan kulkas menyumbang sekitar 75% energi harian (10 dari 13,34 kWh), sehingga penghematan paling efektif dimulai dari dua alat tersebut.


# Latar Belakang

Listrik sudah menjadi kebutuhan sehari-hari di rumah tangga. Kulkas, AC, TV, sampai lampu semuanya memakai listrik, tetapi kebanyakan orang tidak tahu alat mana yang paling banyak menghabiskan energi. Akibatnya tagihan listrik sering lebih besar dari perkiraan.

Dalam Teknik Elektro, energi listrik dihitung dari daya dikali lama pemakaian (E = P × t). Untuk satu alat hitungannya mudah, tetapi kalau alatnya banyak dan hasilnya harus diubah ke kWh lalu dikalikan tarif, menghitung secara manual jadi lama dan mudah salah.

Karena itu dibuat program yang dapat mencatat beberapa peralatan beserta daya dan lama pemakaiannya, menghitung energi harian dan bulanan, memperkirakan biaya listrik, dan menunjukkan alat yang paling boros. Hasilnya juga dikelompokkan menjadi konsumsi rendah, sedang, atau tinggi.


# Algoritma

Data masukan berupa pilihan menu, nama peralatan, daya (Watt), lama pemakaian (jam per hari), dan tarif listrik (Rp per kWh).

Proses yang dilakukan:

- Energi harian tiap alat: E = P × t / 1000 (kWh)
- Total energi harian: jumlah energi semua alat
- Total energi bulanan: total harian × 30 hari
- Biaya bulanan: total bulanan × tarif
- Alat terboros: alat dengan energi harian terbesar
- Kategori konsumsi per bulan: rendah (≤ 100 kWh), sedang (≤ 300 kWh), tinggi (> 300 kWh)

Keluaran program berupa daftar peralatan beserta energinya, total energi, perkiraan biaya, kategori konsumsi, alat yang paling boros, dan pesan kesalahan jika input tidak valid.

Langkah-langkahnya sebagai berikut:

1. Mulai.
2. Tentukan konstanta (maksimal 10 alat, 30 hari per bulan, batas kategori) dan tarif awal Rp 1.444,70 per kWh.
3. Tampilkan menu dan baca pilihan pengguna.
4. Pilihan 1: jika data belum penuh, baca nama, daya (lebih dari 0 sampai 10000 W) dan lama pemakaian (lebih dari 0 sampai 24 jam), lalu simpan.
5. Pilihan 2: jika sudah ada data, hitung dan tampilkan energi setiap alat.
6. Pilihan 3: jika sudah ada data, hitung total harian dan cari alat terboros, lalu hitung total bulanan, biaya, dan kategori, kemudian tampilkan hasilnya.
7. Pilihan 4: baca tarif baru dan simpan.
8. Pilihan 5: tampilkan informasi program.
9. Pilihan 6: tampilkan pesan selesai.


11. Pilihan lain: tampilkan pesan kesalahan.
12. Jika pilihan bukan 6, kembali ke langkah 3.
13. Selesai.

# FLowchart
<img width="887" height="520" alt="image" src="https://github.com/user-attachments/assets/ab2d9a15-2768-4663-93f4-2cfe1ea24e00" />


