package importantprogram;

public class PalindromBetween10to200 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=10;
		int p=200;
		while(n<p)
		{
			
			int rev=0;
			int m=n;
			int temp=m;
			
			while(m>0)
			{
				int r=m%10;
				rev=rev*10+r;
				m=m/10;
			
			}
			if(rev==temp)
			{
				System.out.println(rev);
			}
			
			n++;
		}

	}

}
