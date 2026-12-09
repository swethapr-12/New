package work;

import java.util.Scanner;

public class NameAge {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("eneter your name");
		String a = s.nextLine();
		System.out.println("enter your age");
		int b = s.nextInt();
		System.out.println("details");
		System.out.println("Name: "+a);
		System.out.println("Age: "+b);
	}

}
