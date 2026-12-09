package methods;

public class This_Keyword {
	int a;
	static int d;
	public void add (int a)
	{
		this.a=a;
		System.out.println(a);
	}
	public void substract (int b)
	{
		System.out.println(a-b);
	}
	public static void display (int d)
	{

		System.out.println(d);
	}
	
	public static void show (int c)
	{
	
		System.out.println(c-d);
	}
	public static void main(String[] args) {
		This_Keyword i = new This_Keyword();
		i.add(5);
		i.substract(3);
		This_Keyword.show(10);
		This_Keyword.display(1);
	}

}
