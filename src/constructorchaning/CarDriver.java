package constructorchaning;



public class CarDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Car c1=new Car();
		c1.display();
		Car c2 =new Car("AA");
		c2.display();
		Car c3= new Car("XY",897);
		c3.display();
		Car c4=new Car("PQ",786,"Grey2");
		c4.display();
		
	}
		

}
