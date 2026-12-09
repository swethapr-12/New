package methods;

public class This_Constructors {
	public This_Constructors ()
	{
		this (5, 2);

		System.out.println("Good");
	}
	public This_Constructors (int a)
	{
		this();
		
		System.out.println(a);
	}
	public This_Constructors (int a, int b)
	{
		System.out.println(a + b);
	}

	public static void main(String[] args) {
		This_Constructors i = new This_Constructors(5);

	}

}
