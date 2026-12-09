package exceptionhandling;

public class EgNullpointerexception {
	public void display()
	{
		try {
			
		String str=null;
		System.out.println(str.length());
		}
		catch(NullPointerException e)
		{
			System.out.println("exception handled ");
		}
	}

	public static void main(String[] args) {
	  EgNullpointerexception obj=new EgNullpointerexception();
	  obj.display();

	}

}
