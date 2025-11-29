package latihan1;

import java.util.Scanner;

public class soal2 {
	
	    // Prosedur untuk menghitung rata-rata
	    public static void hitungRataRata(Scanner scanner, double[] rataRata) {
	        int jumlah = 0;
	        int total = 0;
	        int input;

	        System.out.println("Masukkan bilangan bulat satu per satu (9999 untuk berhenti):");

	        while (true) {
	            input = scanner.nextInt();
	            if (input == 9999) {
	                break;
	            }
	            total += input;
	            jumlah++;
	        }

	        if (jumlah > 0) {
	            rataRata[0] = (double) total / jumlah;
	        } else {
	            rataRata[0] = 0; // Jika tidak ada data
	        }
	    }

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        double[] hasil = new double[1]; // array untuk menyimpan hasil output dari prosedur

	        hitungRataRata(scanner, hasil);

	        System.out.println("Rata-rata nilai: " + hasil[0]);
	    }
	}

