package array;

public class RemoveValueSpecifiedIndexOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a [] = {65,23,44,22,99,123};
		int index=2;
		int temp [] =new int[a.length-1];
		System.out.println("before removing value");
		   for (int i = 0; i < a.length; i++) {
			   
			   System.out.println(a[i]);
			   
			   
			
		}
		   System.out.println("after remvoing value");
		   for (int i = 0; i < a.length-1; i++) 
		   {
			   if(i<index)
			   {
				   temp[i]=a[i];
			   }
			   
			   else
			   {
				   temp[i]=a[i+1];
			   }
			   System.out.println(temp[i]);
			
		}

	}

}
