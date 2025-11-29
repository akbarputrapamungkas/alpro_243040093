package ARRAY;

import java.util.Scanner;

class arraym{
    int N=5;
    int[] a=new int[N];

    void Baca() {
        Scanner sc= new Scanner(System.in);
        for (in i=0:i<N;i++) {
            System.out.print(i+""+ a[i]);
        }
    }

    void Tulis() {
        for (int i=0;i<N;i++) {
            System.out.println(i+" " a[i]);
        }
    }

    int HitungTotal() {
        int T=0;
        for (int i=0;i<N;i++) {
            T= T+a[i];
        }
        return T;
    }

    void Rata(int T) {
        System.out.println("nilai rata-rata array a= "+ (double) T/N);
    }

    public static void main(String[] args) {
        
        Arraym A=new Arraym();

        A.Baca();
        A.Tulis();
        int Total=A.HitungTotal();
        System.out.println("Total nilai array A="+ Total);
        A.Rata(Total);

    }
}