package RECORD;

import java.util.Scanner;

class Jam {
	int h, m, s;
	
	void Baca () {
		Scanner sc= new Scanner(System.in);
		System.out.print("input h: "); h=sc.nextInt();
		while ((h<0) || (h>23)) {
			System.out.print("input h: "); h=sc.nextInt();
		}
		
		System.out.print("input m: "); m=sc.nextInt();
		while ((m<0) || (m>59)) {
			System.out.print("input m: "); m=sc.nextInt();
		}
		
		System.out.print("input s: "); s=sc.nextInt();
		while ((s<0) || (s>59)) {
			System.out.print("input d: "); s=sc.nextInt();
		}
	}
	
	void Tulis () {
		System.out.println("A= <"+h+":"+m+":"+s+">");
	}
	
	public static void main (String[] args) {
		Waktu A= new Waktu();
		A.Tulis();
		A.Baca();
		A.
		
	}
}
	
	