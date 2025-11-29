package latihan1;

import java.util.Scanner;

public class soal14 {

    // Fungsi lower yang mengubah huruf kecil menjadi huruf besar
    public static String lower(String input) {
        StringBuilder result = new StringBuilder();

        for (char ch : input.toCharArray()) {
            // Jika karakter adalah huruf kecil (a-z), ubah ke huruf besar
            if (ch >= 'a' && ch <= 'z') {
                result.append((char) (ch - 32));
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
        String hasil = lower(inputUser);
        System.out.println("Hasil konversi: " + hasil);
    }
}