# Laporan Tugas Kelompok 2 - COSC6025 Data Structures and Algorithm Analysis

**Sistem Manajemen Playlist Musik (Operasi Array)**

## Question 2 - Analisis Kompleksitas Operasi

Pada analisis ini, `n` adalah jumlah lagu yang sedang tersimpan di playlist (`jumlahLagu`). Playlist disimpan dalam array statis `Lagu[] playlist` berkapasitas maksimum 10.

| Operasi | Kompleksitas | Penjelasan |
|---|---|---|
| Traversal | O(n) | Program mengunjungi setiap lagu dari indeks 0 sampai `jumlahLagu - 1` dan memanggil `tampilkanInfo()` sekali untuk tiap lagu. Banyaknya langkah bertambah sebanding dengan jumlah lagu, sehingga waktunya linear. |
| Searching | O(n) | Pencarian memakai linear search: judul setiap lagu dibandingkan satu per satu dengan judul yang dicari. Kasus terbaik O(1) jika lagu ada di indeks pertama, sedangkan kasus terburuk O(n) jika lagu ada di posisi terakhir atau tidak ditemukan, karena seluruh lagu harus diperiksa. |
| Insertion | O(1) | Lagu baru selalu disimpan di akhir array, yaitu `playlist[jumlahLagu]`, lalu `jumlahLagu` ditambah 1. Pengecekan apakah playlist penuh hanya membandingkan `jumlahLagu` dengan kapasitas. Tidak ada elemen yang perlu digeser, sehingga jumlah langkahnya tetap berapa pun banyaknya lagu. |
| Deletion | O(n) | Penghapusan terdiri dari dua tahap: mencari indeks lagu berdasarkan judul dengan linear search, lalu menggeser semua elemen sesudahnya satu posisi ke kiri agar array tetap rapat. Total langkah pencarian dan penggeseran paling banyak sebanding dengan n, sehingga kompleksitasnya O(n). |

## Question 3 - Mengapa Sorting Termasuk O(n²)

Fitur pengurutan lagu berdasarkan durasi (ascending) menggunakan **Bubble Sort**.

Bubble Sort memakai dua loop bersarang. Loop luar berjalan sebanyak n - 1 putaran. Pada setiap putaran, loop dalam membandingkan pasangan lagu yang bersebelahan dan menukarnya jika durasi lagu di kiri lebih besar daripada lagu di kanan. Setiap putaran membuat satu lagu dengan durasi terbesar berpindah ke posisi akhirnya.

Jumlah perbandingan totalnya adalah:

(n - 1) + (n - 2) + ... + 1 = n(n - 1) / 2

Hasil ini sama dengan (n² - n) / 2. Dalam notasi Big O, konstanta dan suku berderajat lebih rendah diabaikan, sehingga yang tersisa adalah suku dominan n². Karena itu Bubble Sort termasuk O(n²): jika jumlah lagu menjadi dua kali lipat, jumlah perbandingannya menjadi sekitar empat kali lipat.

## Screenshot Hasil Program

_(menyusul setelah kode digabung dan dijalankan, dari folder `tk2/screenshots`)_
