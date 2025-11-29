package ARRAY;

import java.util.Scanner;

import ArrayOfRecord.Barang;

//Array dengan modularitas
class ArrayMChar {
	int N=5;
	char[] a=new char[N];
	
	void Baca( ) {
		Scanner sc= new Scanner(System.in);
		for (int i=0; i<N; i++) {
			System.out.println(i+" input bil: "); a[i]=sc.next().charAt(0);
		}
	}
	
	void Tulis () {
		for (int i=0; i<N; i++) {
			System.out.println(i+" "+ a[i]);
		}
	}
	
	boolean Palindrom() {
	    int i = 0;
	    int j = N - 1;
	    
	    while ((i <= j) && (a[i] == a[j])) {
	        i = i + 1;
	        j = j - 1;
	    }
		
		if (i>j)
			return true;
		else
			return false;	
	}
	
	
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		ArrayMChar A=new ArrayMChar();
		ArrayMChar B=new ArrayMChar();
		
		System.out.print("Array A");
		A.Baca();
		A.Tulis();
		boolean Pal=A.Palindrom();
		System.out.print("Kata A adalah palindrom = "+Pal);
	}
	
}


























