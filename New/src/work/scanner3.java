package work;

import java.util.Scanner;

public class scanner3 {

	public static void main(String[] args) {
		Scanner a= new Scanner(System.in);
		System.out.println("Enter first fraction");
		float b = a.nextFloat();
		System.out.println("Enter second fraction");
		float c = a.nextFloat();
		System.out.println(b*c);
	}

}
