package latihan1;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class soal11 {
    public static String hitungDurasi(String waktuAwal, String waktuAkhir) {
        // Format waktu
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        
        // Parse waktu awal dan akhir
        LocalTime waktuAwalLT = LocalTime.parse(waktuAwal, formatter);
        LocalTime waktuAkhirLT = LocalTime.parse(waktuAkhir, formatter);
        
        // Hitung selisih waktu
        long selisihJam = ChronoUnit.HOURS.between(waktuAwalLT, waktuAkhirLT);
        long selisihMenit = ChronoUnit.MINUTES.between(waktuAwalLT, waktuAkhirLT) % 60;
        long selisihDetik = ChronoUnit.SECONDS.between(waktuAwalLT, waktuAkhirLT) % 60;
        
        // Format hasil
        String hasil = String.format("%02d:%02d:%02d", selisihJam, selisihMenit, selisihDetik);
        
        return hasil;
    }

    public static void main(String[] args) {
        String waktuAwal = "08:00:00";
        String waktuAkhir = "12:30:00";
        
        String durasi = hitungDurasi(waktuAwal, waktuAkhir);
        System.out.println("Durasi: " + durasi);
    }
}
