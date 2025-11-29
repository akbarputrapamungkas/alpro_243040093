package latihan1;

import java.util.Scanner;

public class soal4 {

    // Prosedur untuk menentukan nama hari besok
    public static String hariBesok(String hariSekarang) {
        String hariBesok;
        switch (hariSekarang.toLowerCase()) {
            case "senin":
                hariBesok = "Selasa";
                break;
            case "selasa":
                hariBesok = "Rabu";
                break;
            case "rabu":
                hariBesok = "Kamis";
                break;
            case "kamis":
                hariBesok = "Jumat";
                break;
            case "jumat":
                hariBesok = "Sabtu";
                break;
            case "sabtu":
                hariBesok = "Minggu";
                break;
            case "minggu":
                hariBesok = "Senin";
                break;
            default:
                hariBesok = "Hari tidak valid"; // Jika input tidak valid
                break;
        }
        return hariBesok;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan nama hari sekarang: ");
        String hariSekarang = scanner.nextLine();

        String hasilHariBesok = hariBesok(hariSekarang);
        System.out.println("Hari besok adalah: " + hasilHariBesok);

        scanner.close();
    }
}
