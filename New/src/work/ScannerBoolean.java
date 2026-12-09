package work;

import java.util.Scanner;

public class ScannerBoolean {

	public static void main(String[] args) {
		Scanner a = new Scanner(System.in);
		System.out.println("first value");
		boolean i = a.nextBoolean();
		System.out.println("second value");
		boolean j = a.nextBoolean();
		System.out.println(i&&j);
	}

}
