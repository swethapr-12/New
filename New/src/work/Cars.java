package work;

public class Cars {
	static String a = "Tesla";
	static String b = "Audi";
	static String d = "Toyota";
	String e = "Long Range AWD";
	String f = "40 TFSI";
	String g = "2.8 4x4";
	String h = "Electric, Autopilot";
	String i = "Virtual cockpit, Turbo Engine";
	String j = "Off-road capable, Powerful engine";
	 final String k = "Red";
	final String l = "Silver";
	final String m = "Grey";
 
	public static void main(String[] args) {
		String n = "Tesla Model 3";
		String o = "Audi A4";
		String p = "Toyota Fortuner";
		Cars c=new Cars();
		System.out.println("Name: "+n);
		System.out.println("Model: "+c.e);
		System.out.println("Brand: "+ a);
		System.out.println("Features: "+c.h);
		System.out.println("Colour: "+c.k);
		System.out.println("Name: "+o);
		System.out.println("Model: "+c.f);
		System.out.println("Brand: "+b );
		System.out.println("Features: "+c.i);
		System.out.println("Colour: "+c.l);
		System.out.println("Name: "+p);
		System.out.println("Model: "+c.g);
		System.out.println("Brand: "+d );
		System.out.println("Features: "+c.j);
		System.out.println("Colour: "+c.m);
		
		
		
	}

}
