package exceptionhandling;

public class EgArithmeticexception {
	public void yes()
	{
		int a=8;
		System.out.println(a);
		try {
			int c=a/0;
		}
		catch(ArithmeticException e)
		{
			System.out.println("exception handling");
		}
	    System.out.println("helloooo");
	}
	
      
	public static void main(String[] args) {
		EgArithmeticexception obj=new EgArithmeticexception();
		obj.yes();
	
	

	}

}
