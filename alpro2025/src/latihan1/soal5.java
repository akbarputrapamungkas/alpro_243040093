package latihan1;

import java.util.Scanner;

public class  soal5 {

    // Prosedur untuk menentukan nama hari sebelumnya
    public static String hariSebelumnya(String hariSekarang) {
        String hariSebelumnya;
        switch (hariSekarang.toLowerCase()) {
            case "senin":
                hariSebelumnya = "Minggu";
                break;
            case "selasa":
                hariSebelumnya = "Senin";
                break;
            case "rabu":
                hariSebelumnya = "Selasa";
                break;
            case "kamis":
                hariSebelumnya = "Rabu";
                break;
            case "jumat":
                hariSebelumnya = "Kamis";
                break;
            case "sabtu":
                hariSebelumnya = "Jumat";
                break;
            case "minggu":
                hariSebelumnya = "Sabtu";
                break;
            default:
                hariSebelumnya = "Hari tidak valid"; // Jika input tidak valid
                break;
        }
        return hariSebelumnya;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan nama hari sekarang: ");
        String hariSekarang = scanner.nextLine();

        String hasilHariSebelumnya = hariSebelumnya(hariSekarang);
        System.out.println("Hari sebelumnya adalah: " + hasilHariSebelumnya);

        scanner.close();
    }
}
