package array;

public class BiggestSumOfConsicutiveInArray {
	
	public static void main(String[] args) {
		
		int[] a= {34,90,23,56,67,86};
		
		int sum=0;
		
		int temp []=new int[a.length-1];
		
		int big=temp[0];
		
		for (int i = 0; i < a.length-1; i++)
		{
			for (int j = 0; j < a.length-1; j++) 
			{
			sum=a[i]+a[i+1];
		    }
		temp[i]=sum;
		System.out.println(temp[i]);
		}
		
		
		
		for (int j = 0; j < temp.length; j++) 
		{
			if(big<temp[j])
			{
				big=temp[j];
			}
			
		}
		System.out.println("the biggest sum of consicutive");
		System.out.println(big);
	
}
}




