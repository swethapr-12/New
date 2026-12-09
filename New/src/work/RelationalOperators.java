package work;

public class RelationalOperators {

	public static void main(String[] args) {
		int a = 10;
		int b = 32;
		int c = 12;
		System.out.println(a<b&&a<c);
		System.out.println(a>b||a>c);
		System.out.println(a<=b&&a>=c);
		System.out.println(a>=b||a<c);
		System.out.println(a==b&&a==c);
		System.out.println(a!=b||a==c);
		System.out.println((!(a==b))&&(a==c));
	
		
	}

}
