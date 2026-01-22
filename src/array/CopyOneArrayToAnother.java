package array;

public class CopyOneArrayToAnother {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
int [] a= {3,5,2,56,34,23,78};
		
		for (int i = a.length-1; i >= 0; i--) 
		{

         int copy=a[i];
         System.out.println(copy+"\t"+a[i]);
			
		}


	}

}
