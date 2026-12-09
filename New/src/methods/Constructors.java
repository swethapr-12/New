package methods;

public class Constructors {
	Constructors()
	{
		System.out.println("hello");
	}
	Constructors (int a, int b)
	{
		System.out.println(a*b);
	}
	Constructors(String a)
	{
		
		System.out.println(a);
	}
	Constructors (String a, int c)
	{
		System.out.println("Name: "+a);
		System.out.println("Age: "+c);
	}
	public static void main(String[] args) {
		
		Constructors obj = new Constructors();
		Constructors obj1 = new Constructors ("hi");
		Constructors obj2 = new Constructors(5,2);
		Constructors obj3 = new Constructors ("Vrinda", 26);
	}   
}
