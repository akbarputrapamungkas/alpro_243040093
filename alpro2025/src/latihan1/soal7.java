package latihan1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class soal7 {
	// Prosedur untuk menghitung jarak hari dari 1-1-1900
    public static void hitungJarakHari(String tanggalInput, long[] hasil) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate tanggal = LocalDate.parse(tanggalInput, formatter);
            LocalDate awal = LocalDate.of(1900, 1, 1);

            long jarak = ChronoUnit.DAYS.between(awal, tanggal);
            hasil[0] = jarak;
        } catch (Exception e) {
            hasil[0] = Long.MIN_VALUE; // penanda error
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan tanggal (dd-mm-yyyy): ");
        String inputTanggal = scanner.nextLine();

        long[] hasil = new long[1];
        hitungJarakHari(inputTanggal, hasil);

        if (hasil[0] == Long.MIN_VALUE) {
            System.out.println("Format tanggal tidak valid.");
        } else {
            System.out.println("Jarak hari dari 1-1-1900: " + hasil[0] + " hari");
        }
    }
}