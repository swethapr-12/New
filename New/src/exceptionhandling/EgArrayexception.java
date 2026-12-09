package exceptionhandling;

public class EgArrayexception {
	public void array()
	{
		try {
		
		int a[]= new int [4];
		a[0]=4;
		a[1]=2;
		a[2]=0;
		a[3]=9;
		a[4]=6;
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("exception handled");
		}
		System.out.println("array");
	}

	public static void main(String[] args) {
	 EgArrayexception obj=new EgArrayexception();
	 obj.array();

	}

}
