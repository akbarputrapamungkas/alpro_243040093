package latihan1;

import java.util.Scanner;

public class soal15 {

    // Fungsi upper yang mengubah huruf besar menjadi huruf kecil
    public static String upper(String input) {
        StringBuilder result = new StringBuilder();

        for (char ch : input.toCharArray()) {
            // Jika karakter adalah huruf besar (A-Z), ubah ke huruf kecil
            if (ch >= 'A' && ch <= 'Z') {
                result.append((char) (ch + 32));
            } else {
                result.append(ch); // karakter lain tetap
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Minta input dari user
        System.out.print("Masukkan kata atau kalimat: ");
        String inputUser = scanner.nextLine();

        // Proses dan tampilkan hasil
        String hasil = upper(inputUser);
        System.out.println("Hasil konversi: " + hasil);
    }
}