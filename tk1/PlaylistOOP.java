/*
 * Tugas Kelompok 1 - COSC6025 Data Structures and Algorithm Analysis
 * Sistem Manajemen Playlist Musik
 *
 * Anggota Kelompok:
 *   1. Genta Gilang Galuh - NIM: 2902858603
 *   2. Nita               - NIM: ..........
 *   3. Najwa              - NIM: 2902834396
 *   4. Pandawa            - NIM: ..........
 *   5. Reza               - NIM: ..........
 *
 * Isi hanya bagian masing-masing.
 */

// ===== [Q1] class Lagu | Genta & Nita =====
class Lagu {
    // atribut dibuat private supaya hanya bisa diakses lewat getter dan setter (enkapsulasi)
    private String judul;
    private String artis;
    private double durasi; // dalam menit, contoh 3.5 berarti 3 menit 30 detik

    // constructor untuk membuat objek lagu baru dengan judul, artis, dan durasi
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // getter, setter, dan tampilkanInfo() diisi Nita di bawah ini

}


// ===== [Q2] class User | Najwa =====
//Parent class sebagaii induk bagi Admin dan Member
class User {

    //Atribut nama dibuat private untuk enkapsulasi
    private String nama;

    //Constructor untuk menginstal nama pengguna
    public User(String nama) {
        this.nama = nama;
    }

    //Getter untuk mengambil nilai nama 
    public String getNama() {
        return nama;
    }

    //Setter untuk mengubah nilai nama
    public void setNama(String nama) {
        this.nama = nama;
    }

    //Method
    public void tampilkanAkses() {
        System.out.println("Akses pengguna playlist");
    }

}

// ===== [Q2] class Admin | Najwa =====
class Admin extends User {

    // Constructor untuk menginisialisasi Admin
    public Admin(String nama) {
        super(nama);
    }

    // Method untuk menambahkan lagu ke dalam array playlist
    public int tambahLagu(Lagu[] playlist, int jumlahLagu, Lagu lagu) {

        // Memeriksa apakah array masih memiliki ruang
        if (jumlahLagu < playlist.length) {
            playlist[jumlahLagu] = lagu;

            System.out.println("Lagu berhasil ditambahkan!");
            return jumlahLagu + 1;
        }

        // Jika array penuh, jumlah lagu tidak berubah
        System.out.println("Playlist sudah penuh!");
        return jumlahLagu;
    }

    // Method untuk menampilkan seluruh lagu dalam playlist
    public void tampilkanDaftarLagu(Lagu[] playlist, int jumlahLagu) {

        System.out.println("\n=== DAFTAR PLAYLIST ===");

        for (int i = 0; i < jumlahLagu; i++) {
            playlist[i].tampilkanInfo();
        }
    }

    // Implementasi polymorphism khusus untuk Admin
    @Override
    public void tampilkanAkses() {
        System.out.println("Admin " + getNama()
                + " memiliki akses untuk mengelola playlist.");
    }
}


// ===== [Q2] class Member | Pandawa =====


// ===== main program PlaylistOOP | Nita =====

