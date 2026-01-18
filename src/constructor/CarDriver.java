package constructor;

public class CarDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//by using reference variable
		
      /* Car c1=new Car();
       
       c1.name="Maruti";
       c1.price=12345;
       c1.color="white";
       System.out.println(c1.name);
       System.out.println(c1.price);
       System.out.println(c1.color);
       c1.display();
       
       System.out.println("==========================");
       
       //by using methods
       
       c1.setValue("HONDA", 98765, "Red");
       
       System.out.println(c1.name);
       System.out.println(c1.price);
       System.out.println(c1.color);
       c1.display();
       */
       
       // by using constructor
       
       Car c2=new Car("BMW", 45678, "black");
       c2.display();
       
       

	}

}
