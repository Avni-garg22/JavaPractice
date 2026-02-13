package Strings;

import java.util.Scanner;

public class StringBufferPallindrome {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	String st=sc.nextLine();
	StringBuffer s=new StringBuffer(st);
	StringBuffer s1=new StringBuffer(st).reverse();
	System.out.println(s1.toString().equalsIgnoreCase(s.toString())); //Madam input
}
}
