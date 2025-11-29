package ArrayOfRecord;

import java.util.Scanner;

public class ArrBarang {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan kata: ");
        String kata = input.nextLine();

        // Ubah ke array of char
        char[] huruf = kata.toCharArray();

        // Membalik array
        System.out.print("Hasil dibalik: ");
        for (int i = huruf.length - 1; i >= 0; i--) {
            System.out.print(huruf[i]);
        }

        System.out.println();
        input.close();
    }
}