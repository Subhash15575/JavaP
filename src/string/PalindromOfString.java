package string;

public class PalindromOfString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="MAM";
		char [] ch=s.toCharArray();
		
		String rev="";
		
		for (int i = ch.length-1; i >= 0; i--) {
			
			rev=rev+ch[i];
			
		}
		if(s.equals(rev)) {
			System.out.println("Palindrom");
		}
		else
		{
			System.out.println("Not Palidrom");
		}

	}

}
