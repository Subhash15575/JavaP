package basicprogram;

public class PrintSumOfAllDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=3425;
		int sum=0;
		while(n>0)
		{
			int r=n%10;
			sum=sum+r;
			n=n/10;
		}
		System.out.println(sum);

	}

}
