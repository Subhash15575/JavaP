package basicprogram;

public class PrintSumOfEvenDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=389476;
		int sum=0;
		while(n>0)
		{
			
				int r=n%10;
				if(n%2==0)
				{
					sum=sum+r;
				}
				n=n/10;
				
			
		}
		System.out.println(sum);

	}

}
