package Collections;

public class Wrapper2 {
public static void main(String[] args) {
	int num=42;
	Integer i=new Integer(num);
	System.out.println("Using constructor: "+i);
	
	Integer in=Integer.valueOf(num);
	System.out.println("Using valueOf(): "+num);
	
	Integer n=num;
	System.out.println("Using auto-boxing: "+n);
}
}
