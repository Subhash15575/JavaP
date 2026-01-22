package string;

public class OccuranceEachAlphabetInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
         String s="subhash chandra bind";
		
		  char [] ch=s.toCharArray();
		     
		     int [] temp=new int[ch.length];
		     int r=-1;
		
		   for (int i = 0; i < ch.length; i++) {
			   int count=1;
			   
			 for (int j = i+1; j < ch.length; j++) {
				 
				 if(ch[i]==ch[j])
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
		   for (int i = 0; i < temp.length; i++) {
			
			if(temp[i]!=r && ch[i]!=' ')
			{
				System.out.println(ch[i]+"\t"+temp[i]);
			}
			
		}
			

	}

	}

