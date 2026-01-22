package array;

public class DuplicateElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {23,78,78,23,45,67,45,67,3,2,4,2,5};
	
		
		for (int i = 0; i < a.length; i++) {
			
			for (int j = i+1; j < a.length; j++) {
				
				if(a[i]==a[j])
				{
					System.out.println(a[i]);
				}
			}
		

	}


	}
}
