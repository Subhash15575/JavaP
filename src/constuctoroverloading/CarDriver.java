package constuctoroverloading;

public class CarDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Car c1=new Car();
		c1.display();
		Car c2 =new Car("AAB");
		c2.display();
		Car c3= new Car("XYZ",8976);
		c3.display();
		Car c4=new Car("PQR",7865,"Grey");
		c4.display();
		

	}

}
