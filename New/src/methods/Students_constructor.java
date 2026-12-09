package methods;

public class Students_constructor {
	
	Students_constructor(String a, String b, String c)
	{
		System.out.println("Name: "+a);
		System.out.println("Class: "+b);
		System.out.println("Institution: "+c);
		System.out.println();
	}

	public static void main(String[] args) {
		Students_constructor i = new Students_constructor("Rain", "S1C", "MVHSS");
		Students_constructor i1= new Students_constructor("Sirius", "B.Tech", "John cox");
		Students_constructor i2= new Students_constructor ("Crescent", "M.Tech", "Edure");
		

	}

}
