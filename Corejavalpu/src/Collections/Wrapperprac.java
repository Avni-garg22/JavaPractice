package Collections;

public class Wrapperprac {
public static void main(String[] args) {
	double num=45.67;
	Double d=new Double(num);
	System.out.println(d);
	System.out.println(d.getClass().getName());
	
	int n=10;
	Long o= (long) n;
	System.out.println(o);
	System.out.println(o.getClass().getName());
	
	int a=20;
	Double du=Double.valueOf(a);
	System.out.println(du);
	System.out.println(Double.class.getName()); //using class reference
	System.out.println(du.getClass().getName()); //using object
	
	char ch='A';
	Character c=ch;
	System.out.println(c.getClass().getName());
	System.out.println(c.getClass());
	
}
}
