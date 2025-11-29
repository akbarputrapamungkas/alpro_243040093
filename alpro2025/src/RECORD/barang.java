package RECORD;

import java.util.Scanner;

class Barang {
    String kode;
    String nama;
    int harga;
    int stok;

    // Poin 1.2: Prosedur untuk membaca nilai dari keyboard
    public void isiData(Scanner sc) {
        System.out.print("  Masukkan kode barang : ");
        this.kode = sc.nextLine();
        System.out.print("  Masukkan nama barang : ");
        this.nama = sc.nextLine();
        System.out.print("  Masukkan harga       : ");
        this.harga = sc.nextInt();
        System.out.print("  Masukkan stok        : ");
        this.stok = sc.nextInt();
        sc.nextLine(); // Membersihkan buffer newline setelah nextInt()
    }

    // Poin 1.2: Prosedur untuk menampilkan nilai atribut ke layar
    public void tampilData() {
        System.out.println("  Kode  : " + this.kode);
        System.out.println("  Nama  : " + this.nama);
        System.out.println("  Harga : " + this.harga);
        System.out.println("  Stok  : " + this.stok);
    }
}

// Kelas utama untuk menjalankan program
class InventarisTokoDinamis {

    // Poin 1.4.i: Prosedur untuk input seluruh elemen array
    // (Metode ini SAMA SEKALI TIDAK BERUBAH)
    public static void inputSeluruhArray(Barang[] arr, int n, Scanner sc) {
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Masukkan Data Barang ke-" + (i + 1) + " ---");
            arr[i] = new Barang(); // Buat objek baru untuk setiap elemen array
            arr[i].isiData(sc);
        }
    }

    // Poin 1.4.ii: Prosedur untuk menampilkan seluruh elemen array
    // (Metode ini SAMA SEKALI TIDAK BERUBAH)
    public static void tampilSeluruhArray(Barang[] arr, int n) {
        System.out.println("\n=============================");
        System.out.println("     DATA SELURUH BARANG");
        System.out.println("=============================");
        for (int i = 0; i < n; i++) {
            System.out.println("--- Data Barang ke-" + (i + 1) + " ---");
            arr[i].tampilData();
        }
    }

    // Poin 1.5: Program utama
    // (BAGIAN INI YANG DIMODIFIKASI)
    public static void main(String[] args) {
        // Deklarasi variabel yang dibutuhkan
        int jumlahBarang; // <-- PERUBAHAN: N tidak lagi final, tapi variabel
        Scanner scanner = new Scanner(System.in);

        // <-- PERUBAHAN: Tanyakan jumlah N ke pengguna
        System.out.print("Masukkan jumlah barang yang ingin diinput: ");
        jumlahBarang = scanner.nextInt();
        scanner.nextLine(); // Membersihkan buffer setelah nextInt()

        // <-- PERUBAHAN: Gunakan 'jumlahBarang' untuk membuat array
        Barang[] listBarang = new Barang[jumlahBarang];

        System.out.println("Program Inventaris Toko (N=" + jumlahBarang + ")");
        
        // Memanggil prosedur/fungsi
        // Gunakan 'jumlahBarang' sebagai parameter 'n'
        inputSeluruhArray(listBarang, jumlahBarang, scanner);
        tampilSeluruhArray(listBarang, jumlahBarang);

        scanner.close();
    }
}