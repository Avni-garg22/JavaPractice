package Strings;

public class StringImmutable {

	public static void main(String[] args) {
		String s1="hii";
		String s2="byee";
		String s3=s2;
		System.out.println(s1==s3);
		System.out.println(s2==s3);
		
		s2="wow";
		System.out.println(s2==s3);
		
		s3="hii";
		System.out.println(s1==s3);
	}
}
