package work;

import java.util.Scanner;

public class scanner4 {

	public static void main(String[] args) {
		Scanner s = new Scanner (System.in);
		System.out.println("enter first number");
		double a = s.nextDouble();
		System.out.println("enter second number");
		double b = s.nextDouble();
		System.out.println(a/b);
	}

}
