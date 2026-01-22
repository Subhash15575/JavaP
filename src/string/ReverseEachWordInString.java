package string;

public class ReverseEachWordInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="subhash chandra bind jaunpur uttar pradesh ";
		String[] word = s.split(" ");
		for (int i = 0; i < word.length; i++) {
			
			char [] ch=word[i].toCharArray();
			for (int j = ch.length-1; j >= 0; j--) {
				
				System.out.print(ch[j]);
				
			}
			System.out.print(" ");
			
		}

	}

}
