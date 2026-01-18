package constructor;

public class Car {
	
	
	String name;
	int price;
	String color;
	
	public void setValue(String n, int p, String c)
	{
		name=n;
		price=p;
		color=c;
	}
	
	Car(String n, int p, String c)
	{
		name=n;
		price=p;
		color=c;
	}

	
	public void display()
	{
		System.out.println("name of the car "+name);
		System.out.println("price of the car "+price);
		System.out.println("color of the car "+color);
		System.out.println("=========================");
		
	}
}
