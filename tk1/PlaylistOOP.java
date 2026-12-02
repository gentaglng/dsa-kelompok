/*
 * Tugas Kelompok 1 - COSC6025 Data Structures and Algorithm Analysis
 * Sistem Manajemen Playlist Musik
 *
 * Anggota Kelompok:
 *   1. Genta Gilang Galuh - NIM: ..........
 *   2. Nita               - NIM: ..........
 *   3. Najwa              - NIM: ..........
 *   4. Pandawa            - NIM: ..........
 *   5. Reza               - NIM: ..........
 *
 * Isi hanya bagian masing-masing.
 */

// ===== [Q1] class Lagu | Genta & Nita =====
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

    // Getter untuk mengambil judul lagu.
    public String getJudul() {
        return judul;
    }

    // Setter untuk mengubah judul lagu.
    public void setJudul(String judul) {
        this.judul = judul;
    }

    // Getter untuk mengambil nama artis.
    public String getArtis() {
        return artis;
    }

    // Setter untuk mengubah nama artis.
    public void setArtis(String artis) {
        this.artis = artis;
    }

    // Getter untuk mengambil durasi lagu.
    public double getDurasi() {
        return durasi;
    }

    // Setter untuk mengubah durasi lagu.
    public void setDurasi(double durasi) {
        this.durasi = durasi;
    }

    // Method untuk menampilkan informasi lengkap lagu.
    public void tampilkanInfo() {
        System.out.println("Judul  : " + judul);
        System.out.println("Artis  : " + artis);
        System.out.println("Durasi : " + durasi + " menit");
        System.out.println("-------------------------");
    }
}

// ===== [Q2] class User | Najwa =====


// ===== [Q2] class Admin | Najwa =====


// ===== [Q2] class Member | Pandawa =====


// ===== main program PlaylistOOP | Nita =====

