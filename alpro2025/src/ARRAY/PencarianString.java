package ARRAY;

import java.util.Scanner;

public class PencarianString {

    // Poin 2.2.i: Prosedur untuk input nilai setiap elemen array
    public static void inputDataArray(String[] arr, int n, Scanner sc) {
        System.out.println("--- Masukkan " + n + " Elemen Array String ---");
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan data ke-" + (i + 1) + ": ");
            arr[i] = sc.nextLine();
        }
    }

    // Poin 2.2.ii: Prosedur untuk menampilkan (output) nilai array
    public static void tampilDataArray(String[] arr, int n) {
        System.out.println("\n--- Isi Array ---");
        for (int i = 0; i < n; i++) {
            System.out.println("Indeks " + i + ": " + arr[i]);
        }
    }

    // Poin 2.3: Prosedur/fungsi untuk mencari secara sekuensial
    public static void sequentialSearch(String[] arr, int n, String dicari) {
        boolean ditemukan = false;
        int indeks = -1;

        // Melakukan pencarian sekuensial (satu per satu)
        for (int i = 0; i < n; i++) {
            // Menggunakan .equals() untuk perbandingan String di Java
            if (arr[i].equals(dicari)) {
                ditemukan = true;
                indeks = i;
                break; // Hentikan loop jika data sudah ditemukan
            }
        }

        // Menampilkan hasil
        if (ditemukan) {
            System.out.println("Hasil: Nilai '" + dicari + "' ditemukan pada indeks ke-" + indeks);
        } else {
            System.out.println("Hasil: Nilai '" + dicari + "' tidak ditemukan dalam array.");
        }
    }

    // Poin 2.4: Program utama
    public static void main(String[] args) {
        // Poin 2.1: Definisikan array bertipe string N=100
        final int N = 100;
        String[] dataString = new String[N];

        // Deklarasi variabel yang diperlukan
        Scanner scanner = new Scanner(System.in);
        
        // Memanggil semua fungsi/prosedur
        inputDataArray(dataString, N, scanner);
        tampilDataArray(dataString, N);

        System.out.println("\n--- Pencarian Data Sekuensial ---");
        System.out.print("Masukkan nilai (string) yang ingin dicari: ");
        String nilaiDicari = scanner.nextLine();

        sequentialSearch(dataString, N, nilaiDicari);

        scanner.close();
    }
}