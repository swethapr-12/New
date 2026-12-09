package methods;

public class Method_Overload {
	public void display ()
	{
		System.out.println("Hi");
	}
	public void display (int a)
	{
		System.out.println(a);
	}
	public static void add()
	{
		int a = 4;
		int b = 4;
		System.out.println(a+b);
	}
	public static void add(int a, int b)
	{
		System.out.println(a+b);
	}

	public static void main(String[] args) {
		Method_Overload i = new Method_Overload();
		i.display();
		i.display(6);
		Method_Overload.add();
		Method_Overload.add(5,2); 
	}

}
