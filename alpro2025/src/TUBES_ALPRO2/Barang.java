package TUBES_ALPRO2;

import java.util.Scanner;


class Barang {
 String kode, nama;
 double harga;
 int stok;
 
 void baca() {
  Scanner sc= new Scanner(System.in);
        System.out.print(" input kode: "); kode=sc.next();
        System.out.print(" input nama: "); nama=sc.next();
        System.out.print(" input harga: "); harga=sc.nextDouble();
        System.out.print(" input stok: "); stok=sc.nextInt(); 
 }
 
 void tulis() {
  System.out.print("<"+kode+","+nama+","+harga+","+stok+">");
 }
 
 public static void main(String[] args) {
  Barang A=new Barang();
  A.baca();
  A.tulis();
 }
}
