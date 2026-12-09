package ScannerPractice;

import java.util.Scanner;

public class Scanner_line_Eg {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter first word");
		String a=s.nextLine();
		System.out.println("enter second word");
		String b=s.nextLine();
		System.out.println(a+b);
		
	}

}
