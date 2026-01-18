package basicprogram;

public class CountOddDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=239748967;
		int count=0;
		while(n>0)
		{
			int r=n%10;
			if(r%2==1)
			{
				count++;
			}
			n=n/10;
		}
		System.out.println(count);

	}

}
