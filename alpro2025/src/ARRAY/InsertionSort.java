package ARRAY;

import java.util.Scanner;

public class InsertionSort {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== PROGRAM PENGURUTAN INSERTION SORT ===");
        System.out.print("Masukkan jumlah elemen array: ");
        int n = input.nextInt();

        int[] L = new int[n + 1]; // menggunakan indeks mulai dari 1 agar sesuai dengan algoritma

        // Input elemen-elemen array
        System.out.println("\nMasukkan elemen-elemen array:");
        for (int i = 1; i <= n; i++) {
            System.out.print("L[" + i + "] = ");
            L[i] = input.nextInt();
        }

        // Proses pengurutan (Insertion Sort)
        for (int i = 2; i <= n; i++) {
            int y = L[i];   // elemen yang akan disisipkan
            int j = i - 1;
            boolean ketemu = false;

            // geser elemen ke kanan selama belum menemukan posisi yang tepat
            while ((j >= 1) && (!ketemu)) {
                if (y < L[j]) {
                    L[j + 1] = L[j]; // geser ke kanan
                    j = j - 1;
                } else {
                    ketemu = true; // posisi ditemukan
                }
            }

            // sisipkan elemen di posisi yang sesuai
            L[j + 1] = y;
        }

        // Output hasil pengurutan
        System.out.println("\nHasil pengurutan secara menaik:");
        for (int i = 1; i <= n; i++) {
            System.out.print(L[i] + " ");
        }

        System.out.println("\n\n=== Pengurutan selesai ===");
        input.close();
    }
}
