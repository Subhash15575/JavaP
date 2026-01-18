package basicprogram;

public class CountEvenDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=23456;
		int count=0;
		while(n>0)
		{
			int r=n%10;
			if(r%2==0)
			{
				count++;
			}
			n=n/10;
		}
		System.out.println(count);

	}

}
