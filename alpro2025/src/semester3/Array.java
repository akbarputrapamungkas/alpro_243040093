package semester3;

import java.util.Scanner;

class Array {
	public static void main (String [] args) {
		Scanner sc= new Scanner(System.in);
		int N=5;
		int[] a=new int[N];
		int[] b=new int[N];
		
		System.out.println("Array A");
		for (int i=0; i<N;i++) {
			System.out.print(i+" input bil: "); a[i]=sc.nextInt();
		}
		
		for (int i=0; i<N;i++) {
			System.out.println(i+" "+ a[i]);
		}
		
		int Sum=0;
		for (int i=0; i<N;i++) {
			Sum=Sum+(i);
		}
		
		System.out.println("Total isi Array A= "+Sum);
		System.out.println("Nilai rata Array A= "+Sum/N);
		
		System.out.println("Array B");
		for (int i=0; i<N;i++) {
			System.out.print(i+" input bil: "); b[i]=sc.nextInt();
		}
		
		for (int i=0; i<N;i++) {
			System.out.println(i+" "+ b[i]);
		}
	}
}