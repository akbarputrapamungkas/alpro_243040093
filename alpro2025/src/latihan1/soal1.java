package latihan1;

import java.util.Scanner;

public class soal1 {

    // Prosedur untuk menghitung jumlah N bilangan genap pertama (0, 2, 4, ...)
    public static void hitungJumlahGenap(int N, int[] hasilJumlah) {
        int jumlah = 0;
        int hitung = 0; // penghitung berapa bilangan genap sudah dijumlahkan

        for (int i = 0; hitung < N; i =i + 2) {
            jumlah += i;
            hitung++;
        }

        hasilJumlah[0] = jumlah;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input dari user
        System.out.print("Masukkan nilai N: ");
        int N = scanner.nextInt();

        int[] hasil = new int[1];

        // Panggil prosedur
        hitungJumlahGenap(N, hasil);

        // Tampilkan hasil
        System.out.println("Jumlah " + N + " bilangan genap pertama adalah: " + hasil[0]);
    }
}