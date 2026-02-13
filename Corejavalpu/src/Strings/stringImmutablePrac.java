package Strings;

public class stringImmutablePrac {
public static void main(String[] args) {
//	String s="hii";
//	String s1="bye";
//	String s2="bye";
//	System.out.println(s==s1);
//	System.out.println(s1==s2);
//	System.out.println(s1.equals(s2));
//	s2="hello";
//	System.out.println(s1==s2);
//	s1="hii";
//	System.out.println(s==s1);
	
	String s=new String("hii");
	String s1=new String("bye");
	String s2=new String("hello");
	System.out.println(s1==s2);
	s2=new String("Hii");
	System.out.println(s==s2);
	System.out.println(s.equalsIgnoreCase(s2));
	System.out.println(s.compareToIgnoreCase(s2));
}
}
