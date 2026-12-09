package colection;

import java.util.ArrayList;

public class Lists {

	public static void main(String[] args) {
		ArrayList<String>name=new ArrayList<>();
		name.add("hi");
		name.add("hello");
		name.add("yes");
		name.add("no");
		name.remove(3);
		name.add("run");
		name.add("go");
		name.add("jump");
		name.add("run");
		name.remove(2);
       System.out.println(name);
	}

}
