package encapsulation;

public class EncapstuddetailsB extends EncapstuddetailsA{

	public static void main(String[] args) {
		EncapstuddetailsB obj=new EncapstuddetailsB();
		obj.setName("gautham");
		obj.setRegno(1002);
		obj.setCourse("MBA");
		obj.setPassout(2015);
		System.out.println(obj.getName());
		System.out.println(obj.getRegno());
        System.out.println(obj.getCourse());
        System.out.println(obj.getPassout());
        
        
      
	}

}
