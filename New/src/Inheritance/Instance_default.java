package Inheritance;

public class Instance_default {
	String a ;
	int b;
	int c;
	Instance_default(String a, int b, int c)
	{
		this.a=a;
		this.b=b;
		this.c=c;
	}
	public void display ()
	{
		
		System.out.println("Name: "+a);
		System.out.println("Employ ID: "+b);
		System.out.println("Salary: "+c);
	}

	public static void main(String[] args) {
		Instance_default i = new Instance_default("vrinda", 78254, 245558);
		i.display();
	}
}
