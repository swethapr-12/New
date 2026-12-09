package methods;

public class Static_parameterized {
	public static void run (String a)
	{
		System.out.println(a);
	}
public static void add ()
{
	int a = 5;
	int b = 2;
	System.out.println(a+b);
}
public static void substract (int a,int b)
{
	System.out.println(a-b);
}
	public static void main(String[] args) {
		System.out.println("hello");
		Static_parameterized.run("Hi");
		Static_parameterized.add();
		Static_parameterized.substract(8, 5);
	}

}
