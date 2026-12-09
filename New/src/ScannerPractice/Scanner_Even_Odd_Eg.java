package ScannerPractice;

import java.util.Scanner;

public class Scanner_Even_Odd_Eg {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter a number");
		int a=s.nextInt();
		
	
	if(a%2==0)
	{
		System.out.println("even");
	}
	
	else {
		System.out.println("odd");
	}
	}

}
