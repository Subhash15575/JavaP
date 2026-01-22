package array;

public class LargestElementOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a [] = {56,2,86,89,123,4};
		int largest=a[0];
		for (int i = 0; i < a.length-1; i++) {
			
			if(largest<a[i])
			{
				largest=a[i];
			}
			
			
		}
		System.out.println(largest);

	}

}
