package importantprogram;

public class PrintNumberBetween1to30Divisibleby3and9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=1;
		
		while(n<30)
		{
			if(n%3==0 && n%9==0)
			{
				System.out.println(n);
			}
			n++;
		}

	}

}
