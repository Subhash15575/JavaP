package importantprogram;

public class PalindromNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=1221;
		int rev=0;
		int temp=n;
		while(n>0)
		{
			int r=n%10;
			rev=rev*10+r;
			n=n/10;
		}
		if(rev==temp)
		{
			System.out.println("Palindrom");
		}
		else
		{
			System.out.println("Not Palindrom");
		}

		
	}

}
