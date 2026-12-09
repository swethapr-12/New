package accessmodifier;

class Private1 {
	private int a=6;
	private void run()
	{
		System.out.println("go");
	}

	public static void main(String[] args) {
		
		
		
		Private1 obj= new Private1();
	
		System.out.println(obj.a);
		obj.run(); 
	

	}

}
