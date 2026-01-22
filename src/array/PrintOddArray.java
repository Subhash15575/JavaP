package array;

public class PrintOddArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int [] a= {3,5,2,56,34,23,78};
		
		for (int i = a.length-1; i >= 0; i--) 
		{
			if(a[i]%2==1)
			{
			System.out.println(a[i]);
			}
			
		}


	}

}
