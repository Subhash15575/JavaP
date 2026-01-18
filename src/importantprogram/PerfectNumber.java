package importantprogram;

public class PerfectNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=6;
		int i=1;
		int sum=0;
		int temp=n;
		
		while(n/2>=i)
		{
			
			
				if(n%i==0)
				{
					sum=sum+i;
				}
				
			
			i++;
		}
		if(sum==temp)
		{
			System.out.println("Perfect Number");
		}
		else
		{
			System.out.println("Not Perfect Number");
		}

	}

}
