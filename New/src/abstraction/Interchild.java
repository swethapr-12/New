package abstraction;

public class Interchild implements Inter1{
	public void run()
	{
		System.out.println("No non abstract");
	}
	public void verify()
	{
		System.out.println(" only abstract ");
	}
    public void valid()
    {
    	System.out.println(" only abstract class in interface");
    }
    public void display()
    {
    	System.out.println("interface_class relationship");
    }
	public static void main(String[] args) {
		Interchild obj=new Interchild();
		obj.run();
		obj.verify();
		obj.valid();
		obj.display();

	}

}
