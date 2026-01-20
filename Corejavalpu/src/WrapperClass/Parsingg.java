package WrapperClass;

public class Parsingg {
public static void main(String[] args) {
	String s="123";
	int a=Integer.parseInt(s);
	System.out.println(a);
	
	//String s1="123Avi"; //give NumberFormatException
	//int a1=Integer.parseInt(s1);
	//System.out.println(a1);
	
	String s3="123";
	Double d=Double.parseDouble(s3);
	System.out.println(d);
}
}
