package string;

public class CountCharPresentInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="subhash chandra bind";
		
		char [] ch=s.toCharArray();
		int count=0;
		for (int i = 0; i < ch.length; i++) {
			if(ch[i]!=' ')
			{
				count++;
			}
			
			
			
		}
		System.out.println(count);

	}

}
