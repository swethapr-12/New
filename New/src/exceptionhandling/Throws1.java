package exceptionhandling;

public class Throws1 {
	public void display() throws InterruptedException
	{
		int a=6;
		System.out.println(a);
		Thread.sleep(4000);
		System.out.println("hello");
	}

	public static void main(String[] args) throws InterruptedException {
		Throws1 obj=new Throws1();
		obj.display();

	}

}
 