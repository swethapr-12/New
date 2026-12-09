package methods;

public class Variables_Methods {
	int a = 3;
	static String b = "Male";
	public void display (String c)
	{
		System.out.println("Name: "+c);
		
	}
	public static void show (String d)
	{
		System.out.println("Colour: "+d);		
	}

	public static void main(String[] args) {
		String f = "Cat list";
		
		System.out.println("                          "+f);
		Variables_Methods i = new Variables_Methods ();
		System.out.println("                       Number of cats: "+i.a);
		i.display("Ocean");
		System.out.println("Gender: "+b);
		Variables_Methods.show ("black");
		System.out.println();
		i.display("Oranchu");
		System.out.println("Gender: "+b);
		Variables_Methods.show("Orange and white");
		System.out.println();
		i.display("Kaathu");
		System.out.println("Gender: "+b);
		Variables_Methods.show("White and gray");
	}

}
