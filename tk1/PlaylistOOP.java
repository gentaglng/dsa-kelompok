/*
 * Tugas Kelompok 1 - COSC6025 Data Structures and Algorithm Analysis
 * Sistem Manajemen Playlist Musik
 *
 * Anggota Kelompok:
 *   1. Genta Gilang Galuh - NIM: 2902858603
 *   2. Nita               - NIM: 2902869992
 *   3. Najwa              - NIM: 2902834396
 *   4. Pandawa            - NIM: 2702458061
 *   5. Reza               - NIM: ..........
 *
 * Isi hanya bagian masing-masing.
 */

import java.util.ArrayList;
import java.util.Scanner;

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
// Parent class sebagai induk bagi Admin dan Member
abstract class User {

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

    // Method untuk menampilkan seluruh lagu dalam playlist
    public void tampilkanDaftarLagu(Lagu[] playlist, int jumlahLagu) {
        System.out.println("\n=== DAFTAR PLAYLIST ===");

        for (int i = 0; i < jumlahLagu; i++) {
            playlist[i].tampilkanInfo();
        }
    }

    // Method untuk menampilkan hak akses
    abstract public void tampilkanAkses();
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

    // Implementasi polymorphism khusus untuk Admin
    @Override
    public void tampilkanAkses() {
        System.out.println(
                "\nAdmin "
                        + getNama()
                        + " memiliki akses untuk mengelola playlist.");
    }
}

// ===== [Q2] class Member | Pandawa =====
class Member extends User {
    public Member(String nama) {
        super(nama);
    }

    // Mencari lagu berdasarkan kata kunci pada Judul
    public ArrayList<Lagu> cariLagu(Lagu[] playlist, int jumlahLagu, String kataKunciJudul) {
        ArrayList<Lagu> result = new ArrayList<>();

        for (int i = 0; i < jumlahLagu; i++) {
            // Jika kata kunci terdapat pada judul, maka tambahkan pada hasil
            if (playlist[i].getJudul().toLowerCase().contains(kataKunciJudul.toLowerCase())) {
                result.add(playlist[i]);
            }
        }
        return result;
    }

    // Method untuk mencari rata-rata durasi dari seluruh lagu dalam playlist
    public double getAverageDurasi(Lagu[] playlist, int jumlahLagu) {
        double average = 0;

        for (int i = 0; i < jumlahLagu; i++) {
            average += playlist[i].getDurasi();
        }
        return average / jumlahLagu;
    }

    // Menampilkan detail lagu berdasarkan index playlist
    public void tampilkanDetailLagu(Lagu[] playlist, int jumlahLagu, int indexPlaylist) {
        if (indexPlaylist < jumlahLagu) {
            Lagu lagu = playlist[indexPlaylist];
            lagu.tampilkanInfo();
        } else {
            System.out.println("Lagu tidak ditemukan.");
        }
    }

    // Implementasi polymorphism khusus untuk Member
    @Override
    public void tampilkanAkses() {
        System.out.println(
                "\nMember "
                        + getNama()
                        + " memiliki akses untuk menelusuri lagu pada playlist, melihat detail lagu tertentu dan menghitung durasi rata-rata durasi lagu."
        );
    }
}

// ===== main program PlaylistOOP | Nita =====
public class PlaylistOOP {
    public static void main(String[] args) {

        // Untuk test. Sengaja saya tambahkan buat bantu2
        int jumlahLagu = 0;
        Lagu[] playlist = new Lagu[999];
        Admin admin = new Admin("admin");
        Member memberX = new Member("Member X");

        jumlahLagu = admin.tambahLagu(playlist, jumlahLagu, new Lagu("Arjuna", "Artis A", 3.00));
        jumlahLagu = admin.tambahLagu(playlist, jumlahLagu, new Lagu("Mencari Cinta", "Artis B", 3.50));
        jumlahLagu = admin.tambahLagu(playlist, jumlahLagu, new Lagu("Cinta Melulu", "Artis C", 2.26));

        memberX.tampilkanAkses();
        memberX.tampilkanDaftarLagu(playlist, jumlahLagu);

        System.out.printf("Average durasi: %.2f\n", memberX.getAverageDurasi(playlist, jumlahLagu));

        Scanner sc = new Scanner(System.in);
        System.out.print("\nCari lagu: ");
        String keyword = sc.nextLine();
        sc.close();

        ArrayList<Lagu> result = memberX.cariLagu(playlist, jumlahLagu, keyword);
        System.out.printf("Hasil pencarian lagu dengan kata kunci `%s`:\n", keyword);

        if (!result.isEmpty()) {
            for (Lagu lagu : result) {
                lagu.tampilkanInfo();
            }
        } else {
            System.out.println("Lagu tidak ditemukan.");
        }

        System.out.println("\n\nTampilkan detail lagu ke-3:");
        memberX.tampilkanDetailLagu(playlist, jumlahLagu, 2);
    }
}
