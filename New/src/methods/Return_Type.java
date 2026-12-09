package methods;

public class Return_Type {
	public static String show ()
	{
		String a = "Cat";
		System.out.println(a);
		return a;
	}
	public int add ()
	{  
		int a = 10;
		int b =5;
		int c = a+b;
		System.out.println(c);
		return c;
	}
	public static boolean display (boolean a, boolean b)
	{
		
		System.out.println(b&&a);
		return b;
	}
	public static void main(String[] args) {
		Return_Type.show();
		Return_Type i = new Return_Type();
		System.out.println(i.add ());
		Return_Type.display(true, false);
	}

}
