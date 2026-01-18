package importantprogram;

public class ArmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=370;
		int sum=0;
		int temp=n;
		
		while(n>0)
		{
			int r=n%10;
			sum=sum+r*r*r;
			n=n/10;
			
		}
		if(sum==temp)
		{
			System.out.println("Armstrong");
		}
		else
		{
			System.out.println("Not Armstrong");
		}

	}

}
