package work;

import java.util.Scanner;

public class SCANNERchar {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter first character");
	   char a = s.next().charAt(0);
		System.out.println("Enter second character");
		char d = s.next().charAt(0);
		System.out.println(a);
		
	}

}
