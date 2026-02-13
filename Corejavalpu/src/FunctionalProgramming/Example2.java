package FunctionalProgramming;
import java.util.Arrays;
import java.util.List;
import java.util.Collections;

public class Example2 {
public static void main(String[] args) {
	
	//lambda with respect to collection
	
	List<Integer> l=Arrays.asList(20,40,30,0); //added elements in one line, didn't use l.add()
//	for(Integer i:l) {
//		System.out.println(i);
//	}
	
	
	//n is local variable
	l.forEach(n->System.out.println(n)); //for each loop using lambda
	
	//to sort the elements
	Collections.sort(l,(a,b)->a.compareTo(b)); //directly 
	System.out.println(l);
	
	//can do like this also
	Collections.sort(l,(a,b)->a-b); 
	System.out.println(l);
	
	//shorter way
	l.sort((a,b)->b-a); //descending order
	System.out.println(l);
	
}
}
