package importantprogram;

public class SqrtDigitofNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=2346;
		while(n>0)
		{
			int r=n%10;
			if(r%2==1)
			{
			System.out.println(r*r);
			}
			n=n/10;
		}

	}

}
