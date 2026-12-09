package ScannerPractice;

import java.util.Scanner;

public class Scanner_evennumber_Eg {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter a number");
		int a=s.nextInt();
		
		
	
	{
		for(int e=1;e<a;e++)
		{
			if(e%2==0)
				System.out.println(e);
		}
	}

}
}
