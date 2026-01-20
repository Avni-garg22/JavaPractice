package Strings;

class Comparing {
public static void main(String[] args) {
	String s1="Avi";
	String s2="avi";
	
	System.out.println(s1.equals(s2));
	
	System.out.println(s1.compareTo(s2));
	
	System.out.println(s1.compareToIgnoreCase(s2));
	System.out.println(s2.equalsIgnoreCase(s1));
	
	String s3="preeti";
	String s4="Kavu";
	
	System.out.println(s3==s2);
	System.out.println(s3.equals(s4));
	System.out.println(s3.equalsIgnoreCase(s4));
	System.out.println(s3.compareTo(s4));
	System.out.println(s3.compareToIgnoreCase(s4));
}
}
