package basicprogram;

public class PrintSumOfOddDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=34589;
		int sum=0;
		while(n>0)
		{
			int r=n%10;
			if(r%2==1)
			{
				sum=sum+r;
			}
			n=n/10;
		}
		System.out.println(sum);

	}

}
