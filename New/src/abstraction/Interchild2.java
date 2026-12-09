package abstraction;

public class Interchild2 implements Interp1{
	public void display()
	{
		System.out.println("hi");
	}
	public void run()
	{
		System.out.println("mom");
	}
    public void show()
    {
    	System.out.println("dad");
    }
    
    public void go()
    {
    	System.out.println("son");
    }
	public static void main(String[] args) {
		Interchild2 obj=new Interchild2();
		obj.display();
		obj.run();
		obj.show();
		obj.go();

	}

}
