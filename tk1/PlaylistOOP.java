/*
 * Tugas Kelompok 1 - COSC6025 Data Structures and Algorithm Analysis
 * Sistem Manajemen Playlist Musik
 *
 * Anggota Kelompok:
 *   1. Genta Gilang Galuh - NIM: 2902858603
 *   2. Nita               - NIM: 2902869992
 *   3. Najwa              - NIM: 2902834396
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

