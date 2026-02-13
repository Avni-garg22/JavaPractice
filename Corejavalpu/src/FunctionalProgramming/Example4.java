package FunctionalProgramming;
import java.util.*;

public class Example4 {
public static void main(String[] args) {
	List<String> l=new ArrayList(Arrays.asList("avi","Shubhi","Prithvi","Sakshi"));
	System.out.println(l);
	
	l.replaceAll(s->s.toLowerCase());
	System.out.println(l);
	
	//if string length is greater than 4 replace Withfirst three character	
	l.replaceAll(s->s.length()>4?s.substring(0,3):s);
	System.out.println(l);
	
	//replace a with*
	l.replaceAll(s->s.replace("a","*"));
	System.out.println(l);
	
}
}
