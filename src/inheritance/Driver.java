package inheritance;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		B b1=new B();
		System.out.println(b1.a);
		System.out.println(b1.b);
		b1.testA();
		b1.testB();
		System.out.println("=================");
		C c1=new C();
		System.out.println(c1.a);
		System.out.println(c1.c);
		c1.testA();
		c1.testC();
		System.out.println("==============");
		D d1=new D();
		System.out.println(d1.a);
		System.out.println(d1.b);
		System.out.println(d1.d);
		d1.testA();
		d1.testB();
		d1.testD();
		System.out.println("===============");
		E e1=new E();
		System.out.println(e1.a);
		System.out.println(e1.b);
		System.out.println(e1.e);
		e1.testA();
		e1.testB();
		e1.testE();
		

	}

}
