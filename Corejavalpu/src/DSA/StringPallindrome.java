package DSA;
import java.util.*;

public class StringPallindrome {
public static void main(String[] args) {
	String s="Aviva";
	String rev="";
	
	for(int i=s.length()-1;i>=0;i--) {
		rev=rev+s.charAt(i);
	}
	if(s.equalsIgnoreCase(rev))
		System.out.println("yeahh!");
	else
		System.out.println("oh no!");
}
}
