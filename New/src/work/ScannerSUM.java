package work;

import java.util.Scanner;

public class ScannerSUM {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter starting range");
		int a = s.nextInt();
		System.out.println("Enter ending range");
		int b = s.nextInt();
		int c =0;
		for(int i=a; i<=b; i++)
		{
			if(i%2==0)
			{
			c=c+i;	
			}
		}
		System.out.println("Sum: "+c);
	}

}
