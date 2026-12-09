package methods;

public class This_Current_Class {
	public void show ()
	{
		System.out.println("Hello");
	}
	public void sample ()
	{
		this.show();
		System.out.println("Hi");
		this.add();
 
	}
	public void add ()
	{
		int a = 4;
		int b = 8;
		System.out.println(a+b);
	}
	public static void main(String[] args) {
		This_Current_Class i = new This_Current_Class();
		i.sample();
	}

}
