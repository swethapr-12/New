package Inheritance;

public class Super_Child extends Super_Parent{
	int a =2;
	public void show()
	{
		System.out.println(a);
		System.out.println(super.a);
		super.display();
	}
	Super_Child()
	{
		super("Crescent");
	}

	public static void main(String[] args) {
		Super_Child i = new Super_Child ();
		i.show();
	}

}
