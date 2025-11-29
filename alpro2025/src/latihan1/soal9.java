package latihan1;

import java.util.Scanner;

public class soal9 {
	// Fungsi untuk menghitung jarak antara dua titik
    public static double jarak(double x1, double y1, double x2, double y2) {
        double dx = x1 - x2;
        double dy = y1 - y2;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input titik pertama
        System.out.print("Masukkan x1: ");
        double x1 = scanner.nextDouble();
        System.out.print("Masukkan y1: ");
        double y1 = scanner.nextDouble();

        // Input titik kedua
        System.out.print("Masukkan x2: ");
        double x2 = scanner.nextDouble();
        System.out.print("Masukkan y2: ");
        double y2 = scanner.nextDouble();

        // Hitung dan tampilkan jarak
        double hasil = jarak(x1, y1, x2, y2);
        System.out.printf("Jarak antara kedua titik adalah: %.2f\n", hasil);
    }
}