package semester3;

import java.util.Scanner;

public class pertemuan2 {
    static final int N = 5; // jumlah elemen array

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[N];

        // Input data
        for (int i = 0; i < N; i++) {
            System.out.print("Input bil ke-" + (i + 1) + ": ");
            a[i] = sc.nextInt();
        }

        // Output data
        System.out.println("\nData yang dimasukkan:");
        for (int i = 0; i < N; i++) {
            System.out.println("a[" + i + "] = " + a[i]);
        }

        sc.close();
    }
}
