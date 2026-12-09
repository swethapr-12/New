package Inheritance;

public class Single_Child extends Single_Parent {
	public void show ()
	{
		System.out.println("Puppy");
	}

	public static void main(String[] args) {
		Single_Child i = new Single_Child();
		i.show ();
		i.display();
	}

}
