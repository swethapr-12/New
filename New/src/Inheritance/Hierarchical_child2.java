package Inheritance;

public class Hierarchical_child2 extends Hierarchical_Parent{
	public void show (char a)
	{
		System.out.println(a);
	}

	public static void main(String[] args) {
		Hierarchical_child2 i = new Hierarchical_child2();
		Hierarchical_child1 j = new Hierarchical_child1();
		i.show('F');
		i.add();
		j.substract(15,13);
		
	}

}
 