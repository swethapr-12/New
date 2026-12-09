package work;

public class Multi_sum01 {

	public static void main(String[] args) {
		int a[][]= {{1,2},{3,4}};
		int b =0;
		for (int i=0; i<a.length;i++)
		{
			for (int j=0; j<a[0].length; j++)
			{
				b= b + a[i][j]; 
			}
		}
		System.out.println(b);
	}

}
