package ARRAY; // <-- Paket Anda tetap sama

import java.util.Arrays;
import java.util.Scanner; // <-- Diperlukan untuk membaca input

// --- NAMA KELAS DIUBAH ---
public class BubleSort {

    // --- Fungsi binarySearch1 (TETAP ADA, MESKIPUN NAMA KELAS BEDA) ---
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

    // --- Fungsi BubbleSort1 (BERDASARKAN ALGORITMA ANDA) ---
    public static void bubbleSort1(int[] L, int n) {
        // DEKLARASI
        int i;   // { pencacah untuk jumlah langkah }
        int k;   // { pencacah, untuk pengapungan pada setiap langkah }
        int temp; // { peubah bantu untuk pertukaran }

        // ALGORITMA (disesuaikan untuk 0-based indexing Java)
        for (i = 0; i < n - 1; i++) {
            for (k = n - 1; k > i; k--) {
                if (L[k] < L[k - 1]) {
                    // { pertukarkan L[k] dengan L[k-1] }
                    temp = L[k];
                    L[k] = L[k - 1];
                    L[k - 1] = temp;
                }
            }
        }
    }

    // --- Fungsi main ---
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

        System.out.println("-----------------------------------------");
        System.out.println("Data array (sebelum diurutkan): " + Arrays.toString(data));

        // 5. PENTING: Menggunakan Bubble Sort
        bubbleSort1(data, n);
        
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
        
        System.out.println("-----------------------------------------");
//        System.out.println("Selesai melakukan 3x pencarian.");

        // 9. Tutup scanner (di luar loop)
        scanner.close();
    }
}