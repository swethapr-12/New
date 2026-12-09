package Inheritance;

public class Multi_child2 extends Multi_child1{
	public void print (String a, String b)
	{
		System.out.print(a);
		System.out.print(b);
	}

	public static void main(String[] args) {
		Multi_child2 i = new Multi_child2();
		i.show();
		i.display();
		i.print("Pinky, ", "Blanky");
	}

}
