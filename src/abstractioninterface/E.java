package abstractioninterface;

public class E implements A,D {
	
	public void test()
	{
		System.out.println("this is multiple inheritance");
	}
	
	public static void main(String[] args) {
		
		
		E e=new E();
		e.test();
	}

}
