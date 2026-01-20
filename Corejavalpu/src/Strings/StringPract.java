package Strings;

public class StringPract {
	
public static void main(String[] args) {
	String s1="hai";
	String s2="bye";
	System.out.println(s1==s2); //compare reference
	System.out.println(s1.equals(s2)); //compare content
	
	String s3=new String("hai");
	System.out.println(s1==s3); //compare reference
	System.out.println(s1.equals(s3)); //compare content

}
}
