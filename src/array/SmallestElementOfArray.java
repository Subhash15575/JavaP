package array;

public class SmallestElementOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a [] = {56,2,86,89,123,4};
		int smallest=a[0];
		for (int i = 0; i < a.length-1; i++) {
			
			if(smallest>a[i])
			{
				smallest=a[i];
			}
			
			
		}
		System.out.println(smallest);
	}

}
