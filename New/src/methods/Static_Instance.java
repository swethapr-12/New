package methods;

public class Static_Instance {
	public static void add ()
	{
		int a = 10;
		int b = 20;
		System.out.println(a+b);
	}
	public static void divide(int a, int b)
	{
		System.out.println(a/b);
	}
	public void multiply ()
	{
		int a =8;
		int b=5;
		System.out.println(a*b);
	}
    public void display (String a, char b)
    {
    	System.out.print(a+" ");
    	System.out.print(b);
    }
	public static void main(String[] args) {
		Static_Instance.add();
		Static_Instance.divide (10,2);
		Static_Instance i = new Static_Instance ();
		i.multiply();
		i.display("Vrinda", 'B');
	}

}
