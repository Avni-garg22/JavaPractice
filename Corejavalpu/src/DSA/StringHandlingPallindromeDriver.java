package DSA;
import java.util.*;

class StringHandlingPallindromeDriver {
	
	StringHandlingPallindromeDriver(String s){
		s=s.replaceAll("\\s","").toLowerCase();
		String t="";
	for(int i=s.length()-1;i>=0;i--) {
		t+=s.charAt(i);
	}
	if(t.equals(s)) {
		System.out.println("palindrome");
	}else
		System.out.println("wowwh");
}
}
