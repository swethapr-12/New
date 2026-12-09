package methods;

public class Students_instPara {
	public void run(String a, int b, String c)
	{
		System.out.println("Name: "+a);
		System.out.println("Age: "+b);
		System.out.println("Qualification: "+c);
		System.out.println();
	}
	public static void main(String[] args) {
		Students_instPara i =new Students_instPara ();
				
			i.run("Gopika", 26, "B.Tech");	
			i.run("Johitha",27, "M.Tech");
			i.run("Annie", 30, "Diploma");
	}

}
