package array;

public class OccuranceOfEachElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {23,78,23,78,23,45,67,45,67,2,3,2,4,2,5};
		int temp[] =new int[a.length];
		int r=-1;
		
		for (int i = 0; i < a.length; i++) {
			int count=1;
			for (int j = i+1; j < a.length; j++) {
				
				if(a[i]==a[j])
				{
					count++;
					temp[j]=r;
				}
			}
			if(temp[i]!=r)
			{
				temp[i]=count;
			}
			
			
		}
		for (int i = 0; i < temp.length; i++) 
		{
			if(temp[i]!=r)
			{
				System.out.println(a[i]+"\t"+temp[i]);
			}
		}

	}

}
