package work;

public class Prime {

	public static void main(String[] args) {
		int a=9;
		int count=0;
		for(int i=2;i<=a/2;i++)
		{
			if(a%i==0)
			{
				count++;
			}
			
		}
		if(count>0)
		{
			System.out.println("not prime");
		}
		else {
			System.out.println("prime");
		}
		}
	}


