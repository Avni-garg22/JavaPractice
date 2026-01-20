package Strings;

public class charArray {
public static void main(String[] args) {
	char[] c= {'a','b','c','d'};
	//passing character array to String type object
	String s=new String(c);
	System.out.println(s);
	
	for(int i=0;i<s.length();i++) {
		System.out.println(s.charAt(i));
	}
}
}
