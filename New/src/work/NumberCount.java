package work;

public class NumberCount {

	public static void main(String[] args) {
		int a = 343558;
		int count = 0;
		while (a!=0)
		{
			a=a/10;
			count++;
		}
		System.out.println(count);
	}

}
