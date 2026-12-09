package work;

public class Add_Matrices {

	public static void main(String[] args) {
		int a[][]= {{1,2},{3,4}};
		int b[][]= {{5,6},{7,8}};
		int c[][]=new int [2][2];
		int d=0;
		for (int i=0;i<a.length;i++)
		{
			for(int j=0;j<a[0].length;j++)
			{
				c[i][j] = a[i][j]+b[i][j];
				System.out.print(c[i][j]+" ");
				
				d=d+c[i][j];
			} 
			System.out.println();
		}
		System.out.println("Total sum: "+d);

	} 
}
