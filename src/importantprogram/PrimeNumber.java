package importantprogram;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=2;
		
		boolean isPrime=false;
		if(n<=1)
		{
			isPrime=false;
			
		}
		for (int i = 2; i<=n; n++) {
			if(n%2==0)
			{
				isPrime=true;
			}
			break;
			
		}
		if(isPrime)
		{
			System.out.println("Not Prime Number");
		}
		else
		{
			System.out.println("Prime Number");
		}

	}

}
