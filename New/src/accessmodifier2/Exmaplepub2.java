package accessmodifier2;

import accessmodifier.ExamplePublic;

public class Exmaplepub2 {
	public void example()
	{
		System.out.println("hi");
	}

	public static void main(String[] args) {
		Exmaplepub2 obj =new Exmaplepub2();
		obj.example();
		ExamplePublic obj1=new ExamplePublic();
			obj1.publicmethod();

	}

}
