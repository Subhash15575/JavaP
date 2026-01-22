package array;

public class PrintAverageOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
int [] a= {3,5,2,56,34,23,78};
double sum=0;
double avg=1;
		
		for (int i = a.length-1; i >= 0; i--) 
		{
			sum = sum+a[i];
			avg=(sum/a.length);
			
			
		}
		System.out.println(avg);


	}

}
