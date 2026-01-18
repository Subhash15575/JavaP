package basicprogram;

public class PrintEvenDigitReverseOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=24589;
		while(n>0)
		{
			if(n%2==0)
			{
				int r=n%10;
				System.out.println(r);
			}
			n=n/10;
		}

	}

}
