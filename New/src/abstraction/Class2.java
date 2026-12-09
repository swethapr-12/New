package abstraction;

public class Class2 extends Class1 {
	public void display()
	{
		System.out.println("show");
	}
	
	void run()
	{
		System.out.println("abstract");
	}
    void walk()
    {
    	System.out.println("abstract class");
    }
	public static void main(String[] args) {
		Class2 obj =new Class2();
		obj.display();
		obj.run();
		obj.show();
		obj.walk();
		

	}

}
