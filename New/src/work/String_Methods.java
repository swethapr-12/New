package work;

public class String_Methods {

	public static void main(String[] args) {
		String a = " Good morning ";
		String b = "HI";
		String c = "hi";
		System.out.println(a.length());
		System.out.println(a.trim());
		System.out.println(b.equals(c));
		System.out.println(a.charAt(3));
		System.out.println(a.concat(b));
		System.out.println(a.contains(b));
		System.out.println(b.equalsIgnoreCase(c));
		System.out.println(b.toLowerCase());
		System.out.println(a.toUpperCase());
		System.out.println(a.replace('o', 'u'));
		System.out.println(a.isEmpty());
	}

}
