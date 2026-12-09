package work;

import java.util.Scanner;

public class ScannerPerimeter {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter first value");
		double l = s.nextDouble();
		System.out.println("enter second value");
		double b = s.nextDouble();
		System.out.println(2*(l+b));
	}

}
