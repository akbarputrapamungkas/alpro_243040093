package ARRAY;

import java.util.Scanner;

class ArrayM {
    int N = 5;
    int[] a = new int[N];

    void Baca() {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < N; i++) {
            System.out.print("input bil: ");
            a[i] = sc.nextInt();
        }
    }

    void Tulis() {
        for (int i = 0; i < N; i++) {
            System.out.println(i + " " + a[i]);
        }
    }

    int HitungTotal() {
        int T = 0;
        for (int i = 0; i < N; i++) {
            T = T + a[i];
        }
        return T;
    }

    void Rata(int T) {
        System.out.println("nilai rata-rata array A = " + (double) T / N);
    }

    int GetMin() {
        int M = a[0];
        for (int i = 0; i < N; i++) {
            if (a[i] < M) {
                M = a[i];
            }
        }
        return M;
    }

    // Sequential Search (versi biasa)
    void SeqSearch() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input data yang dicari: ");
        int x = sc.nextInt();

        int i = 0;
        while ((i < N) && (a[i] != x)) {
            i++;
        }

        if (i < N)
            System.out.println("Ketemu di indeks ke-" + i);
        else
            System.out.println("Tidak ketemu");
    }

    // Sequential Search (versi boolean)
    void SeqSearchBool() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input data yang dicari: ");
        int x = sc.nextInt();

        int i = 0;
        boolean ketemu = false;

        while ((i < N) && (!ketemu)) {
            if (a[i] == x)
                ketemu = true;
            else
                i++;
        }

        if (ketemu)
            System.out.println("Ketemu di indeks ke-" + i);
        else
            System.out.println("Tidak ketemu");
    }

    // Konversi String ke Integer Array
    void KonversiStrToInt() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan data (dipisah spasi): ");
        String line = sc.nextLine();

        String[] parts = line.split(" ");
        for (int i = 0; i < parts.length && i < N; i++) {
            a[i] = Integer.parseInt(parts[i]);
        }

        System.out.println("Data berhasil dikonversi ke array integer:");
        Tulis();
    }

    // Membalik String
    void MembalikString() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan string yang ingin dibalik: ");
        String s = sc.nextLine();

        String balik = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            balik += s.charAt(i);
        }

        System.out.println("String setelah dibalik: " + balik);
    }

    public static void main(String[] args) {
        ArrayM A = new ArrayM();
        ArrayM B = new ArrayM();

        System.out.println("Array A");
        A.Baca();
        A.Tulis();
        int Total = A.HitungTotal();
        System.out.println("Total nilai array A = " + Total);
        A.Rata(Total);

        int Min = A.GetMin();
        System.out.println("Nilai terkecil array A = " + Min);

        // Sequential search biasa dan boolean
        System.out.println("\n--- Sequential Search ---");
        A.SeqSearch();

        System.out.println("\n--- Sequential Search (Boolean Version) ---");
        A.SeqSearchBool();

        System.out.println("\nArray B");
        B.Baca();
        B.Tulis();

        // Tambahan fitur lain seperti di kelas
        System.out.println("\n--- Konversi String ke Integer Array ---");
        A.KonversiStrToInt();

        System.out.println("\n--- Membalik String ---");
        A.MembalikString();
    }
}