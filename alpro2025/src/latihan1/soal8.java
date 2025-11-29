package latihan1;

import java.time.*;
import java.time.format.DateTimeFormatter;

public class soal8 {
    private LocalTime waktuSekarang;
    private LocalDate tanggalSekarang;
    private String namaHari;

    public soal8(String jam, String tanggal, String namaHari) {
        DateTimeFormatter formatterJam = DateTimeFormatter.ofPattern("HH:mm:ss");
        DateTimeFormatter formatterTanggal = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        waktuSekarang = LocalTime.parse(jam, formatterJam);
        tanggalSekarang = LocalDate.parse(tanggal, formatterTanggal);
        this.namaHari = namaHari;
    }

    public void updateWaktu() {
        waktuSekarang = waktuSekarang.plusSeconds(1);

        if (waktuSekarang.equals(LocalTime.MIN)) {
            tanggalSekarang = tanggalSekarang.plusDays(1);
            namaHari = getNamaHari(tanggalSekarang.getDayOfWeek());
        }
    }

    public void printWaktu() {
        System.out.println("Waktu: " + waktuSekarang);
        System.out.println("Tanggal: " + tanggalSekarang);
        System.out.println("Nama Hari: " + namaHari);
    }

    private String getNamaHari(DayOfWeek hari) {
        switch (hari) {
            case MONDAY:
                return "Senin";
            case TUESDAY:
                return "Selasa";
            case WEDNESDAY:
                return "Rabu";
            case THURSDAY:
                return "Kamis";
            case FRIDAY:
                return "Jumat";
            case SATURDAY:
                return "Sabtu";
            case SUNDAY:
                return "Minggu";
            default:
                return "";
        }
    }

    public static void main(String[] args) throws InterruptedException {
        soal8 jamDigital = new soal8("12:00:00", "01-01-2024", "Senin");

        while (true) {
            jamDigital.printWaktu();
            jamDigital.updateWaktu();
            Thread.sleep(1000); // Tunggu 1 detik
        }
    }
}
