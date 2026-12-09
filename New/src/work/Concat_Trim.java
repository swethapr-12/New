package work;

public class Concat_Trim {

	public static void main(String[] args) {
		String a = " Good";
		String b = " Morning";
		String c = a.trim();
		System.out.println(c.concat(b));
		System.out.println(a.startsWith(" Go"));
		System.out.println(a.endsWith("od"));
	}

}
