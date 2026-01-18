package basicprogram;

public class PrintEachDigitReverseOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=2348;
		while(n>0)
		{
			int r=n%10;
			System.out.println(r);
			n=n/10;
		}

	}

}
