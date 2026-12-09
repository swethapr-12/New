package work;

public class Array_02Sum {

	public static void main(String[] args) {
		int a[]= {8,6,9,0,7};
		int b[]= {2,4,1,5,3};
		int add[]= new int[5];
		int c=0;
		for (int i =0; i<a.length; i++)
		{
			add[i]=a[i]+b[i];
			c=c+add[i];
			System.out.print(add[i]+",");
		}
		System.out.println();
		System.out.println("sum: "+c);
	}

}
