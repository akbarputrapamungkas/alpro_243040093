package latihan1;

import java.util.Scanner;

public class soal3 {
    
    // Prosedur untuk menghitung rata-rata dan nilai terkecil
    public static void hitungRataRata(Scanner scanner, double[] rataRata, int[] nilaiTerkecil) {
        int jumlah = 0;
        int total = 0;
        int input;
        int terkecil = Integer.MAX_VALUE; // Inisialisasi dengan nilai maksimum integer

        System.out.println("Masukkan bilangan bulat satu per satu (9999 untuk berhenti):");

        while (true) {
            input = scanner.nextInt();
            if (input == 9999) {
                break;
            }
            total += input;
            jumlah++;

            // Memperbarui nilai terkecil
            if (input < terkecil) {
                terkecil = input;
            }
        }

        if (jumlah > 0) {
            rataRata[0] = (double) total / jumlah;
            nilaiTerkecil[0] = terkecil; // Menyimpan nilai terkecil
        } else {
            rataRata[0] = 0; // Jika tidak ada data
            nilaiTerkecil[0] = 0; // Jika tidak ada data
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] hasilRataRata = new double[1]; // array untuk menyimpan hasil rata-rata
        int[] hasilTerkecil = new int[1]; // array untuk menyimpan hasil nilai terkecil

        hitungRataRata(scanner, hasilRataRata, hasilTerkecil);

        System.out.println("Rata-rata nilai: " + hasilRataRata[0]);
        System.out.println("Nilai terkecil: " + hasilTerkecil[0]);
        
        scanner.close();
    }
}
