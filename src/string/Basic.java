package string;

public class Basic {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1="my name is subhash";
		String s2="my name is subhash";
		System.out.println(s1==s2);//true due to same address
		System.out.println(s1.equals(s2));//true due to same content
		String s3="hi";
		System.out.println(s3);
		String s4=new String();
		System.out.println(s4);//String has no address
		Basic b=new Basic();
		System.out.println(b);//has address
		String s5=new String("this is great");
		String s6=new String("this is great");
		System.out.println(s5==s6);//false due to different address
		System.out.println(s5.equals(s6));//true due to same content

	}

}
