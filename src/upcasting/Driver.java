package upcasting;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//upcasting
		//Food f=new Burger();
		//f.test();
		
		//downcasting
		
		Food f=new Burger();
		Burger b=(Burger)f;
		b.test();
		b.demo();
		
	

	}

}
