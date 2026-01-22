package string;

public class LowerCaseToUpperCaseInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="subhash chandra bind";
		
		  char [] ch=s.toCharArray();
		     
		String u="";
		
		for (int i = 0; i < ch.length; i++) {
			
			char c=(char)(ch[i]-32);
			u=u+c;
			
			
		}
		System.out.println(u);
			

	}

}
