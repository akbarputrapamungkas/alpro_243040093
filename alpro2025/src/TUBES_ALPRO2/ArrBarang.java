package TUBES_ALPRO2;

import java.util.Scanner;

public class ArrBarang {
	int N=3;
	Barang[] a=new Barang[N];

	void baca() {
		  Scanner sc= new Scanner(System.in);
		   Barang x;
		   
		   for (int i=0;i<N;i++) {
			   x=new Barang();
			   System.out.println(i+" input Barang: ");x.baca();
			   a[i]=x;
		   }
	}
		 
		 void tulis() {
			 for (int i=0;i<N;i++) {
				 System.out.println("")
			 }
		  System.out.print("<"+kode+","+nama+","+harga+","+stok+">");
		 }
		 
		 public static void main(String[] args) {
		  ArrBarang A=new ArrBarang();
		  A.baca();
		  A.tulis();
		 }
	
}
