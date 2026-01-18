package basicprogram;

public class PrintSumOfOddBetween35to11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=35;
		int sum=0;
		while(n>11)
		{
			if(n%2==1)
			{
				sum=sum+n;
			}
			n--;
		}
		System.out.println(sum);
		

	}

}
