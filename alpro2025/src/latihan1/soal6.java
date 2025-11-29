package latihan1;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class soal6 {

    // Prosedur untuk mendapatkan tanggal sebelumnya
    public static void tanggalSebelumnya(String tanggalInput, String[] tanggalOutput) {
        try {
            // Format tanggal yang diharapkan
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            // Mengonversi string input menjadi LocalDate
            LocalDate tanggal = LocalDate.parse(tanggalInput, formatter);
            // Mengurangi satu hari
            LocalDate tanggalSebelumnya = tanggal.minusDays(1);
            // Menyimpan hasil ke dalam array output
            tanggalOutput[0] = tanggalSebelumnya.format(formatter);
        } catch (DateTimeParseException e) {
            tanggalOutput[0] = "Tanggal tidak valid"; // Jika format tidak valid
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan tanggal (dd-mm-yyyy): ");
        String tanggalInput = scanner.nextLine();

        String[] tanggalOutput = new String[1]; // Array untuk menyimpan hasil output
        tanggalSebelumnya(tanggalInput, tanggalOutput);

        System.out.println("Tanggal sebelumnya adalah: " + tanggalOutput[0]);
        scanner.close();
    }
}
