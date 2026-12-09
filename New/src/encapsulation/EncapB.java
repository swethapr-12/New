package encapsulation;

public class EncapB {

	public static void main(String[] args) {
		EncapA obj=new EncapA();
		obj.setName("asha");
		obj.setAge(22);
		obj.setSalary(10000);
		System.out.println(obj.getName());
		System.out.println(obj.getAge());
		System.out.println(obj.getSalary());

	}

}
