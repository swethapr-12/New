package Inheritance;

public class C2_Multi extends C1_multi{
	public void print ()
	{
		System.out.println("hello");
	}
	public static void add (int a, int b)
	{
		System.out.println(a+b);
	}
	public static void main(String[] args) {
		C2_Multi i = new C2_Multi ();
		i.print();
		C2_Multi.add(5, 5);
		i.display();
		P_Multi.show("Vrinda", 26);
		P_Multi.add(25000, 25000);
		P_Multi.display('B');
		i.show("Software testing");
	}

}
