package ARRAY; // <-- Paket Anda tetap sama

import java.util.Arrays;
import java.util.Scanner; // <-- Diperlukan untuk membaca input

public class PencarianBiner {

    // --- Fungsi binarySearch1 Anda (TIDAK BERUBAH) ---
    public static int binarySearch1(int[] L, int n, int x) {
        
        int i, j;
        int k = -1;
        boolean ketemu;

        i = 0;
        j = n - 1;
        ketemu = false;

        while (!ketemu && (i <= j)) {
            k = (i + j) / 2;

            if (L[k] == x) {
                ketemu = true;
            } else {
                if (L[k] < x) {
                    i = k + 1;
                } else {
                    j = k - 1;
                }
            }
        }

        if (ketemu) {
            return k;
        } else {
            return -1;
        }
    }

    // --- Fungsi main (DIMODIFIKASI UNTUK INPUT 3X) ---
    public static void main(String[] args) {
        
        // 1. Buat objek Scanner untuk membaca input
        Scanner scanner = new Scanner(System.in);

        // 2. Minta pengguna memasukkan ukuran array
        System.out.print("Masukkan jumlah elemen array: ");
        int n = scanner.nextInt();
        
        // 3. Buat array 'data' sesuai ukuran
        int[] data = new int[n];

        // 4. Minta pengguna memasukkan semua elemen array
        System.out.println("Masukkan " + n + " elemen (angka):");
        for (int i = 0; i < n; i++) {
            System.out.print("Data ke-" + (i + 1) + ": ");
            data[i] = scanner.nextInt();
        }

        // 5. PENTING: Urutkan array
        Arrays.sort(data);
        
        System.out.println("-----------------------------------------");
        System.out.println("Data array (setelah diurutkan): " + Arrays.toString(data));
        System.out.println("Banyak data (n): " + n);
        System.out.println("-----------------------------------------");

        // --- TAMBAHAN: Loop untuk mencari 3 kali ---
        for (int pencarianKe = 1; pencarianKe <= 3; pencarianKe++) {
            System.out.println("\n[Pencarian ke-" + pencarianKe + " dari 3]");
            
            // 6. Minta pengguna memasukkan angka yang dicari
            System.out.print("Masukkan angka yang ingin Anda cari: ");
            int angkaCari = scanner.nextInt();

            // 7. Panggil fungsi pencarian
            int hasil = binarySearch1(data, n, angkaCari);

            // 8. Tampilkan hasil pencarian
            System.out.println("Mencari angka: " + angkaCari);
            if (hasil != -1) {
                System.out.println("Hasil: Angka ditemukan pada indeks ke-" + hasil);
            } else {
                System.out.println("Hasil: Angka tidak ditemukan.");
            }
        }
        // --- Akhir loop tambahan ---
        
        System.out.println("-----------------------------------------");
        System.out.println("Selesai melakukan 3x pencarian.");

        // 9. Tutup scanner (di luar loop)
        scanner.close();
    }
}