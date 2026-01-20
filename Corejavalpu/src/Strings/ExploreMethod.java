package Strings;

public class ExploreMethod {
public static void main(String[] args) {
	String s1="avi garg 12";
	String s2="ahubhi";
	
	System.out.println(s1.length()); //Counts all characters, including spaces
	System.out.println(s1.concat("avi")); //join strings or any String u can pass //Appends "avi" at the end
	System.out.println(s1.concat(s2)); 
	System.out.println(s1.charAt(2)); //character at particular position;
	System.out.println(s1.compareTo(s2)); //check from ist char and return ascii value difference
	System.out.println(s1.startsWith("m"));
	System.out.println(s1.endsWith("vi"));
	System.out.println(s1.toUpperCase());
	System.out.println(s2.toLowerCase());
	System.out.println(s1.trim()); //trim starting free spaces
	System.out.println(s1.split(" ")); //Printing directly prints memory reference
	 System.out.println(s2.replace( 'a', 's')); //Replaces all a with s
	 
	 String[] arr = s1.split(" ");  //split in array of string

	 for(String word : arr) {
	     System.out.println(word);
	 }
	 
	 String s="Welcome to india to visit";
	 String[] ar=s.split("to");
	 //System.out.println(ar[3]); //ArrayIndexOutOfBound
	 System.out.println(ar[1]);
	 
	 
	
}
}
