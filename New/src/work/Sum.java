package work;

public class Sum {

	public static void main(String[] args) {
		int a = 10;
		double b = 25; 
		System.out.println("========= Arithematic Operators ========");
		System.out.println("sum: "+ (a+b));
		System.out.println("substract: "+ (b-a));
		System.out.println("multiply: "+ a*b);
		System.out.println("divide: "+ b/a);
		System.out.println("mode: " + b%a);
		System.out.println("========= Relational Operators =========");
		int c=5;
	    int d = 10;
		System.out.println(c>d);
		System.out.println(c<d);
		System.out.println(c<=d);
		System.out.println(c>=d);
		System.out.println(c==d);
		System.out.println(c!=d);
		System.out.println("======== Logical Operators =========");
		boolean e = true;
		boolean f = false;
		System.out.println(e&&f);
		System.out.println(e||f);
		System.out.println(!f);
		System.out.println(!e);
		System.out.println("========= Increment/Decrement=========");
		int g = 8;
		g++;
		System.out.println(g);
		g--;
		System.out.println(g);
		System.out.println("========= Assignment Operator");
		int h = 9;
		int j = h;
		System.out.println(j);
		
		
		
	}

}
