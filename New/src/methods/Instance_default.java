package methods;

public class Instance_default {
	public void display()
	{
		int a = 5;
		System.out.println(a);
	}
	
	public void add ()
	{
		int a = 4;
		int b = 6;
		System.out.println(a+b);
	}
	public void multiply ()
	{
		int a = 2;
		int b = 9;
		System.out.println(a*b);
	}

	public static void main(String[] args) {
		Instance_default obj = new Instance_default();
		obj.display();
		obj.add();
		obj.multiply();
	}

}
