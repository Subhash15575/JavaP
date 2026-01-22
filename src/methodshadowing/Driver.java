package methodshadowing;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Mango m=new Mango();
		m.test();
		System.out.println(m.b);
		System.out.println(m.a);
		Fruit f=new Fruit();
		f.test();
		System.out.println(f.a);
		System.out.println(f.b);

	}

}
