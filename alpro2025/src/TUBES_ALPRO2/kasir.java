package TUBES_ALPRO2;

import java.util.Scanner;

public class kasir {

	boolean cekDataBarang() {
		  boolean Ada=true;
		  
		  
		  return Ada; 
		 }
		 
		 boolean login() {
		  String pass="1234567"
		  Scanner sc = new Scanner(System.in);
		  boolean ok=true;
		  System.out.println("Pin :"); String Pin=sc.next();
		  if (pass.equals(Pin))
			  ok=true;
		  else
			  ok=false;
		  return ok;
		  
		  return ok; 
		 }
		 
		 void BuatFaktur() {
			 System.out.println("Pin :");
		  
		 }
		 void Blokir() {
		  
		 }
		 public static void main(String[] args) {
		  kasir A= new kasir();
		  //  database barang sudah ada
		  // login sebagai kasir:
		  //     sukses:
		  //        buat sebuah resi/faktur baru, input data pembelian (1 s.d barang), simpan dan cetak
		  //     gagal: 
		  //         ulang login max 2x, jika masih gagal blokir
		  if (A.cekDataBarang()==false) {
		   System.out.println("Database barang belum ada");
		  } else {
		   if (A.login()==true) {
		    
		   }else {
		    if (A.login()==true) {
		     A.BuatFaktur();
		    } else
		     A.Blokir();
		   } 
		  }
		 }
}
