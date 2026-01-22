package array;

public class PrintMissingElementOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] a= {5,15,23,40};
		for (int i = 0; i < a.length-1; i++) {
			
			for (int j = a[i]+1; j < a[i+1]; j++) {
				
				System.out.println(j);
				
			}
			
		}

	}

}
