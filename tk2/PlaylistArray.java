/*
 * Tugas Kelompok 2 - COSC6025 Data Structures and Algorithm Analysis
 * Sistem Manajemen Playlist Musik (Operasi Array)
 *
 * Anggota Kelompok:
 *   1. Genta Gilang Galuh - NIM: 2902858603
 *   2. Nita               - NIM: 2902869992
 *   3. Najwa              - NIM: 2902834396
 *   4. Pandawa            - NIM: 2702458061
 *   5. Reza               - NIM: 2902843904
 *
 * Isi hanya bagian masing-masing.
 */

import java.util.Scanner;

// ===== class Lagu (dari TK1) | Genta =====
class Lagu {

    // Atribut private untuk menerapkan enkapsulasi.
    private String judul;
    private String artis;
    private double durasi;

    // Constructor untuk menginisialisasi data lagu.
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // Getter dan setter untuk mengakses atribut lagu.
    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getArtis() {
        return artis;
    }

    public void setArtis(String artis) {
        this.artis = artis;
    }

    public double getDurasi() {
        return durasi;
    }

    public void setDurasi(double durasi) {
        this.durasi = durasi;
    }

    // Menampilkan informasi lagu dalam satu baris, contoh: Yellow - Coldplay (4.10 menit)
    public void tampilkanInfo() {
        System.out.printf("%s - %s (%.2f menit)%n", judul, artis, durasi);
    }
}

// ===== class PlaylistArray =====
public class PlaylistArray {

    // Kapasitas maksimum playlist sesuai ketentuan soal.
    private static final int KAPASITAS = 10;

    // Array statis penyimpan objek lagu dan jumlah slot yang sudah terisi.
    private Lagu[] playlist = new Lagu[KAPASITAS];
    private int jumlahLagu = 0;

    // Scanner bersama untuk membaca input dari konsol.
    private Scanner scanner;

    // Constructor, menerima scanner dari main lalu mengisi beberapa lagu awal.
    public PlaylistArray(Scanner scanner) {
        this.scanner = scanner;
        playlist[0] = new Lagu("Perfect", "Ed Sheeran", 4.23);
        playlist[1] = new Lagu("Shivers", "Ed Sheeran", 3.50);
        jumlahLagu = 2;
    }

    // ===== [Q1] Traversal: tampilkanSemuaLagu | Reza =====
    public void tampilkanSemuaLagu() {
    }

    // ===== [Q1] Insertion: tambahLagu | Reza =====
    public void tambahLagu() {
    }

    // ===== [Q1] Deletion: hapusLagu | Pandawa =====
    public void hapusLagu() {
    }

    // ===== [Q1] Searching: cariLagu | Pandawa =====
    public void cariLagu() {
    }

    // ===== [Q3] Sorting: urutkanLaguBerdasarkanDurasi | Najwa =====
    public void urutkanLaguBerdasarkanDurasi() {


        //memeriksa apakah playlist masih kosong
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
            return;
            
        }

        //bubbleshot berdasarkan durasi lagu
       for (int i = 0; i < jumlahLagu - 1; i++) {
        for (int j = 0; j < jumlahLagu - 1 - i; j++) {

            if (playlist[j].getDurasi() > playlist[j + 1].getDurasi()) {

                // Menukar posisi dua objek lagu.
                Lagu temp = playlist[j];
                playlist[j] = playlist[j + 1];
                playlist[j + 1] = temp;
            }
        }
    }

    System.out.println("\n=== Playlist Diurutkan Berdasarkan Durasi ===");

    //Menampilkan hasil sorting
    for (int i = 0; i <jumlahLagu; i++) {
        System.out.println((i + 1) + ". ");
        playlist[i].tampilkanInfo();
    }

    



    // ===== [Q1] Menu interaktif dan main program | Pandawa =====
    public static void main(String[] args) {
    }
}
