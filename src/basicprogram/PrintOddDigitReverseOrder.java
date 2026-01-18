package basicprogram;

public class PrintOddDigitReverseOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=789543;
		while(n>0)
		{
			if(n%2==1)
			{
				int r=n%10;
				System.out.println(r);
			}
			n=n/10;
		}

	}

}
