package Streams;

import java.util.Arrays;
import java.util.*;

public class Example {
public static void main(String[] args) {
	//Arrays dont have streams
	int[] arr= {10,20,30,40,53};
	Arrays.stream(arr)
	      .filter(x->x%2==1)
	      .forEach(System.out::println);
	
	List<Integer> l=new ArrayList(Arrays.asList(10,12,67,89,20,30,40));
	l.stream()
	.filter(x->x%3==0 && x%5==0)
	.forEach(System.out::println);
	
	List<String> s=new ArrayList(Arrays.asList("Avi","Shubhi","Gugu","PSquare"));
	s.stream()
	.filter(x->x.toLowerCase().startsWith("a"))
	.forEach(System.out::println);
	
	//otherWay
	List<String> s1=new ArrayList(Arrays.asList("Avi","Shubhi","Gugu","PSquare"));
	s1.stream().filter(x->(x.charAt(0)=='a' || x.charAt(0)=='A')).forEach(System.out::println);
	
	//to lowercase
	List<String> s2=new ArrayList(Arrays.asList("Avi","Shubhi","Gugu","PSquare"));
	s2.stream().map(x->x.toLowerCase()).forEach(System.out::println);
	System.out.println();
	//to Uppercase
	List<String> s3=new ArrayList(Arrays.asList("Avi","Shubhi","Gugu","PSquare"));
	s3.stream().map(x->x.toUpperCase()).forEach(System.out::print);
	
	//length greater than 3
	//to uppercase
	List<String> s4=new ArrayList(Arrays.asList("Avi","Shubhi","Gugu","PSquare"));
	s4.stream().filter(x->x.length()>4).forEach(System.out::print);
	
	
}
}
