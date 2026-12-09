package accessmodifier2;

import accessmodifier.Protectedexample;

public class Protectedexam extends Protectedexample{
	protected void run()
	{
		System.out.println("run");
	}
	
	void go()
	{
		System.out.println("default");
	}

	public static void main(String args[])
	{
		Protectedexam obj=new Protectedexam();
		obj.display();
		obj.run();
		obj.go();
		
	}
}
