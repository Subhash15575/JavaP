package constuctoroverloading;

public class Car {

	
	String name;
	int price;
	String color;
	
	Car()
	{
		
	}
	Car(String name)
	{
		this.name=name;
	}
	Car(String name,int price)
	{
		this.name=name;
		this.price=price;
	}
	Car(String name,int price,String color)
	{
		this.name=name;
		this.price=price;
		this.color=color;
	}
	public void display()
	{
		System.out.println("name of the car "+name);
		System.out.println("price of the car "+price);
		System.out.println("color of the car "+color);
		System.out.println("=========================");
	
}}
