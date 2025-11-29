package RECORD;

import java.util.Scanner;

class MainRecord {
	public static void main (String [] args) {
		Scanner sc= new Scanner(System.in);
		Titik A=new Titik(), B=new Titik();
		System.out.println("A= <"+A.x+","+A.y+">");
		System.out.println("B= <"+A.x+","+A.y+">");
		
		System.out.println("input x: "); A.x=sc.nextInt();
		System.out.println("input y: "); A.y=sc.nextInt();		
		System.out.println("A= <"+A.x+","+A.y+">");
		B=A;
		System.out.println("B= <"+A.x+","+A.y+">");
	}
}
