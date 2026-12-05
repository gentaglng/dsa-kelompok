/*
 * Tugas Kelompok 1 - COSC6025 Data Structures and Algorithm Analysis
 * Sistem Manajemen Playlist Musik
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

import java.util.ArrayList;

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

    // Atribut nama dibuat private untuk enkapsulasi
    private String nama;

    // Constructor untuk menginisialisasi nama pengguna
    public User(String nama) {
        this.nama = nama;
    }

    // Getter untuk mengambil nilai nama
    public String getNama() {
        return nama;
    }

    // Setter untuk mengubah nilai nama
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

    // Constructor untuk menginisialisasi Member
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
                        + " memiliki akses untuk menelusuri lagu pada playlist, melihat detail lagu tertentu dan menghitung rata-rata durasi lagu.");
    }
}

// ===== main program PlaylistOOP | Genta =====
public class PlaylistOOP {
    public static void main(String[] args) {
        // array untuk menyimpan kumpulan objek lagu, jumlahLagu mencatat slot yang
        // sudah terisi
        Lagu[] playlist = new Lagu[10];
        int jumlahLagu = 0;

        Admin admin = new Admin("Genta");
        Member member = new Member("Nita");

        // polymorphism: tampilkanAkses() dipanggil lewat referensi User,
        // tapi hasilnya berbeda sesuai objek aslinya (Admin atau Member)
        System.out.println("=== HAK AKSES ===");
        User[] daftarUser = { admin, member };
        for (User user : daftarUser) {
            user.tampilkanAkses();
        }

        // admin menambahkan lagu ke playlist lalu melihat daftarnya
        System.out.println("\n=== ADMIN MENAMBAH LAGU ===");
        jumlahLagu = admin.tambahLagu(playlist, jumlahLagu, new Lagu("Bertaut", "Nadin Amizah", 4.5));
        jumlahLagu = admin.tambahLagu(playlist, jumlahLagu, new Lagu("Hati-Hati di Jalan", "Tulus", 4.1));
        jumlahLagu = admin.tambahLagu(playlist, jumlahLagu, new Lagu("Sial", "Mahalini", 4.0));
        jumlahLagu = admin.tambahLagu(playlist, jumlahLagu, new Lagu("Kita Usahakan Rumah Itu", "Sal Priadi", 4.3));
        admin.tampilkanDaftarLagu(playlist, jumlahLagu);

        // member menelusuri lagu yang sudah ditambahkan admin
        System.out.println("\n=== MEMBER MELIHAT PLAYLIST ===");
        member.tampilkanDaftarLagu(playlist, jumlahLagu);

        // member mencari lagu berdasarkan judul, satu yang ada dan satu yang tidak ada
        String[] kataKunci = { "sial", "monokrom" };
        for (String kunci : kataKunci) {
            System.out.println("\n=== MEMBER MENCARI LAGU: " + kunci + " ===");
            ArrayList<Lagu> hasil = member.cariLagu(playlist, jumlahLagu, kunci);
            if (hasil.isEmpty()) {
                System.out.println("Lagu tidak ditemukan.");
            } else {
                for (Lagu lagu : hasil) {
                    lagu.tampilkanInfo();
                }
            }
        }

        // member melihat detail lagu tertentu berdasarkan urutan di playlist
        System.out.println("\n=== MEMBER MELIHAT DETAIL LAGU KE-2 ===");
        member.tampilkanDetailLagu(playlist, jumlahLagu, 1);

        // member menghitung rata-rata durasi semua lagu
        System.out.println("\n=== RATA-RATA DURASI ===");
        System.out.printf("%.2f menit%n", member.getAverageDurasi(playlist, jumlahLagu));
    }
}
