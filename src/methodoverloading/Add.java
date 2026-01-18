package methodoverloading;

public class Add {
	
	int a;
	int b;
	int c;
	int d;
	
	public void sum(int a,int b)
	{
		int sum=a+b;
		System.out.println(sum);
	}
	public void sum(int a, int b, int c)
	{
		int sum=a+b+c;
		System.out.println(sum);
	}
	public void sum(int a, int b, int c, int d)
	{
		int sum=a+b+c+d;
		System.out.println(sum);
	}
	
	
	

}
