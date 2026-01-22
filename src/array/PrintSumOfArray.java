package array;

public class PrintSumOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
int [] a= {3,5,2,56,34,23,78};
int sum=0;
		
		for (int i = a.length-1; i >= 0; i--) 
		{
			sum=sum+a[i];
		}
		System.out.println(sum);


	}

}
