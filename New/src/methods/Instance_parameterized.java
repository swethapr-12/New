package methods;

public class Instance_parameterized {
	public void run (String a)
	{
		System.out.println(a);
	}
public void add (int a, int b)
{
	System.out.println(a+b);
}
public void display (char a, char b)
{
	System.out.print(a+" ");
	System.out.print(b);
}
	public static void main(String[] args) {
		Instance_parameterized obj = new Instance_parameterized();
		obj.run("hi");
		obj.add(2, 3);
		obj.display('g', 'e');
	}

}
