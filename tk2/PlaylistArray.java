/*
 * Tugas Kelompok 2 - COSC6025036 Data Structures and Algorithm Analysis
 * Sistem Manajemen Playlist Musik (Operasi Array)
 *
 * Anggota Kelompok:
 *   1. Genta Gilang Galuh   - NIM: 2902858603
 *   2. Nita                 - NIM: 2902869992
 *   3. Najwa                - NIM: 2902834396
 *   4. Pandawa Bagus Sudewa - NIM: 2702458061
 *   5. Mohamad Reza         - NIM: 2902843904
 *
 * Isi hanya bagian masing-masing.
 */

import java.util.Arrays;
import java.util.InputMismatchException;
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
        System.out.println(this);
    }

    /**
     * Mengembalikan representasi teks lagu, contoh: Yellow - Coldplay (4.10 menit).
     *
     * @return teks berisi judul, artis, dan durasi lagu
     */
    @Override
    public String toString() {
        return String.format("%s - %s (%.2f menit)", judul, artis, durasi);
    }
}

// ===== class PlaylistArray =====
public class PlaylistArray {

    // Kapasitas maksimum playlist sesuai ketentuan soal.
    private static final int KAPASITAS = 10;

    // Array statis penyimpan objek lagu dan jumlah slot yang sudah terisi.
    private Lagu[] playlist =  new Lagu[KAPASITAS];
    private int jumlahLagu = 0;

    private static WithValidationScanner scanner = new WithValidationScanner(new Scanner(System.in));

    /**
     * Constructor: mengosongkan array playlist lalu mengisi sepuluh lagu contoh
     * sehingga seluruh slot array terisi dari awal.
     */
    public PlaylistArray() {
        Arrays.fill(playlist, null);

        // Data awal, hapus atau komen jika tidak diperlukan
        // Semua slot terisi, jadi jumlah lagu disamakan dengan kapasitas array
        jumlahLagu = KAPASITAS;
        playlist[0] = new Lagu("Perfect", "Ed Sheeran", 4.23);
        playlist[1] = new Lagu("Shivers", "Ed Sheeran", 3.50);
        playlist[2] = new Lagu("Fatalis", "Barasuara", 4.05);
        playlist[3] = new Lagu("Merayakan Fana", "Barasuara", 4.46);
        playlist[4] = new Lagu("Horizon", "Glass Beams", 0.42);
        playlist[5] = new Lagu("Mahal", "Glass Beams", 3.21);
        playlist[6] = new Lagu("Ye Ye Ye", "Portura", 3.16);
        playlist[7] = new Lagu("33x", "Perunggu", 7.14);
        playlist[8] = new Lagu("My Favourite Game", "The Cardigans", 3.40);
        playlist[9] = new Lagu("Kabar Bahagia", "Rumahsakit", 3.36);
    }

    // ===== [Q1] Traversal: tampilkanSemuaLagu | Pandawa =====
    /**
     * Menampilkan seluruh lagu dalam playlist secara berurutan,
     * diawali judul playlist dan diakhiri jumlah lagu.
     */
    public void tampilkanSemuaLagu() {
        System.out.print("\nDaftar lagu saat ini:");
        for (int i = 0; i < jumlahLagu; i++) {
            System.out.printf("\n%d. %s", i+1, playlist[i].toString());
        }
        System.out.print("\n--------------------------");
        System.out.printf("\nJumlah Lagu : %d\n", jumlahLagu);
    }

    // ===== [Q1] Insertion: tambahLagu | Reza =====
    /**
     * Menambahkan lagu baru ke dalam array playlist jika kapasitas masih tersedia,
     * kemudian menampilkan daftar lagu terkini.
     */
    public void tambahLagu() {
        // 1. Cek kapasitas array terlebih dahulu sebelum meminta input lagu baru
        if (jumlahLagu >= KAPASITAS) {
            System.out.println("Playlist sudah penuh! Maksimal " + KAPASITAS + " lagu.");
            return;
        }

        // 2. Membaca input judul lagu dari pengguna
        System.out.print("Masukkan judul lagu : ");
        String judul = scanner.nextLine();

        // 3. Membaca input nama artis
        System.out.print("Masukkan artis      : ");
        String artis = scanner.nextLine();

        // 4. Membaca input durasi lagu
        System.out.print("Masukkan durasi (menit): ");
        double durasi = scanner.nextDouble();

        // 5. Membuat objek Lagu baru dan menyimpannya ke indeks terakhir yang tersedia
        playlist[jumlahLagu] = new Lagu(judul, artis, durasi);
        jumlahLagu++; // Menambah jumlah slot lagu yang terisi

        System.out.println("Lagu berhasil ditambahkan!");

        // 6. Menampilkan daftar lagu terkini setelah proses penambahan selesai
        tampilkanSemuaLagu();
    }

    // ===== [Q1] Deletion: hapusLagu | Pandawa =====
    /**
     * Menghapus lagu berdasarkan judul yang dimasukkan pengguna.
     * Cek playlist kosong, baca judul dari masukan, cari indeks lagu,
     * lalu geser sisa elemen ke kiri dan kosongkan slot terakhir.
     */
    public void hapusLagu() {
        if (jumlahLagu == 0) {
            // Jika tidak ada lagu, maka tampilkan pesan berikut
            System.out.println("Tidak ada lagu yang dapat dihapus");
            return;
        }
        String judul = inputString("\nInput judul lagu: ");
        int idxLagu = -1;

        // Telusuri seluruh lagu untuk mencari indeks judul yang cocok
        for (int i = 0; i < jumlahLagu; i++) {
            if (playlist[i].getJudul().equalsIgnoreCase(judul)) {
                // Simpan indeks yang cocok laku hentikan pencarian
                idxLagu = i;
                break;
            }
        }
        if (idxLagu == -1) {
            System.out.println("\nLagu tidak ditemukan.");
        } else {
            // Menggeser elemen-elemen setelah posisi penghapusan
            jumlahLagu--;
            for (int i = idxLagu; i < jumlahLagu; i++) {
                playlist[i] = playlist[i+1];
            }
            // Kosongkan slot sisa agar tidak ada referensi lagu lama yang tertinggal
            Arrays.fill(playlist, jumlahLagu, KAPASITAS, null);
            System.out.println("Lagu berhasil dihapus.");
        }
    }

    // ===== [Q1] Searching: cariLagu | Pandawa =====
    /**
     * Mencari lagu berdasarkan judul yang dimasukkan pengguna.
     * Bila judul cocok, informasi lagu langsung ditampilkan. Bila tidak ada,
     * tampil pesan bahwa lagu tidak ditemukan.
     */
    public void cariLagu() {
        String judul = inputString("\nInput judul lagu: ");

        // Cari indeks lagu yang dicari
        for (int i = 0; i < jumlahLagu; i++) {
            // Apabila sesuai input, maka tampilkan lagu
            if (playlist[i].getJudul().equalsIgnoreCase(judul)) {
                System.out.print("\nLagu ditemukan: ");
                playlist[i].tampilkanInfo();
                return;
            }
        }
        System.out.println("\nLagu tidak ditemukan.");
    }

    // ===== [Q3] Sorting: urutkanLaguBerdasarkanDurasi | Najwa =====
    public void urutkanLaguBerdasarkanDurasi() {

         // mxemeriksa apakah playlist kosong
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }

        // menampilkan playlist sebelum diurutkan
        System.out.println("\n=== Playlist Sebelum Diurutkan ===");
        tampilkanSemuaLagu();

        // bubble sort  berdasarkan durasi secara ascending
        for (int i = 0; i < jumlahLagu - 1; i++) {
            for (int j = 0; j < jumlahLagu - 1 - i; j++) {

                if (playlist[j].getDurasi() > playlist[j + 1].getDurasi()) {

                    // menukar posisi dua objek pada lagu
                    Lagu temp = playlist[j];
                    playlist[j] = playlist[j + 1];
                    playlist[j + 1] = temp;
                }
            }
        }

        // menampilkan playlist setelah diurutkan
        System.out.println("\n=== Playlist Setelah Diurutkan ===");
        tampilkanSemuaLagu();


    }
    



    // ===== [Q1] Menu interaktif dan main program | Pandawa =====
    /**
     * Program utama: menampilkan menu interaktif berulang kali,
     * memproses pilihan pengguna, dan berhenti saat pengguna memilih keluar.
     *
     * @param args argumen baris perintah, tidak digunakan
     */
    public static void main(String[] args) {
        boolean exit = false;
        PlaylistArray playlist = new PlaylistArray();

        do {
            System.out.println("\n=== MENU PLAYLIST MUSIK ===");
            System.out.println("1. Tampilkan semua lagu");
            System.out.println("2. Tambah lagu baru");
            System.out.println("3. Hapus lagu berdasarkan judul");
            System.out.println("4. Cari lagu berdasarkan judul");
            System.out.println("5. Urutkan lagu berdasarkan durasi");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    playlist.tampilkanSemuaLagu();
                    continueAction();
                    break;
                case 2:
                    playlist.tambahLagu();
                    continueAction();
                    break;
                case 3:
                    playlist.hapusLagu();
                    continueAction();
                    break;
                case 4:
                    playlist.cariLagu();
                    continueAction();
                    break;
                case 5:
                    playlist.urutkanLaguBerdasarkanDurasi();
                    continueAction();
                    break;
                case 6:
                    exit = true;
                    break;
                default:
                    System.out.println("Input tidak valid!");
                    break;
            }
            scanner.reset();
        } while (!exit);
        scanner.close();
    }

    /**
     * Menampilkan prompt lalu membaca satu baris teks dari pengguna.
     *
     * @param prompt teks yang ditampilkan sebelum masukan dibaca
     * @return baris teks yang dimasukkan pengguna
     */
    private static String inputString(String prompt) {
        System.out.print(prompt);

        return scanner.nextLine();
    }

    /**
     * Menunggu pengguna menekan Enter sebelum kembali ke menu.
     */
    private static void continueAction() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
}

//region UTILITIES
/**
 * Pembungkus Scanner dengan validasi input.
 * Setiap method membaca masukan pengguna berulang kali sampai nilai
 * yang dimasukkan sesuai tipe yang diharapkan, lalu menampilkan pesan
 * "Input tidak valid!" bila masukan salah.
 */
class WithValidationScanner {
    private final Scanner scanner;

    /**
     * Membuat pembungkus validasi di atas Scanner yang sudah ada.
     *
     * @param scanner Scanner sumber masukan pengguna
     */
    public WithValidationScanner(Scanner scanner) {
        this.scanner = scanner;
    }

    /** @return Scanner asli yang dibungkus. */
    public Scanner getScanner() {
        return scanner;
    }

    /**
     * Membaca satu baris teks dari pengguna.
     *
     * @return baris teks yang dimasukkan pengguna
     */
    public String nextLine() {
        boolean exit = false;
        String line = null;

        do {
            try {
                line = scanner.nextLine();
                exit = true;
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid!");
            }
            scanner.reset();
        } while (!exit);
        return line;
    }

    /**
     * Membaca bilangan bulat dari pengguna.
     * Masukan yang bukan angka bulat akan ditolak dan diminta ulang.
     *
     * @return nilai bilangan bulat hasil masukan pengguna
     */
    public int nextInt() {
        boolean exit = false;
        Integer line = null;
        do {
            try {
                line = Integer.parseInt(scanner.nextLine());
                exit = true;
            } catch (InputMismatchException | NumberFormatException e) {
                System.out.println("Input tidak valid!");
            }
            scanner.reset();
        } while (!exit);
        return line;
    }

    /**
     * Membaca bilangan desimal dari pengguna.
     * Masukan yang bukan angka desimal akan ditolak dan diminta ulang.
     *
     * @return nilai bilangan desimal hasil masukan pengguna
     */
    public double nextDouble() {
        boolean exit = false;
        Double line = null;
        do {
            try {
                line = Double.parseDouble(scanner.nextLine());
                exit = true;
            }  catch (InputMismatchException | NumberFormatException e) {
                System.out.println("Input tidak valid!");
            }
            scanner.reset();
        }  while (!exit);
        return line;
    }

    /** Mengembalikan Scanner ke posisi penanda terakhir yang ditetapkan. */
    public void reset() {
        scanner.reset();
    }

    /** Menutup Scanner dan sumber masukannya. */
    public void close() {
        scanner.close();
    }
}
//endregion UTILITIES