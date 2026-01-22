package array;

public class CopyOneArrayToAnotherArrayReverseOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
int [] a= {3,5,2,56,34,23,78};
		
		for (int i = 0; i<a.length; i++) 
		{

         System.out.println("original array "+a[i]);
      
			
		}
		   System.out.println("=====================");

		
		for (int i = a.length-1; i >= 0; i--) 
		{

         int copy=a[i];
         System.out.println("array in reverse order "+copy);
			
		}

	}

}
