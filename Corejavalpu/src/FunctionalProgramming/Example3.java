package FunctionalProgramming;
//import java.util.Arrays;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.List;
import java.util.*;

public class Example3 {
public static void main(String[] args) {
//	HashMap<Integer,String> m=new HashMap<>();
//	m.put(101, "Dinguiluuuu");
//	m.put(102,"Tinguluuuuu");
//	m.put(103, "Chengiluuu");
//	
//	m.forEach((k,v)->System.out.println(k+","+v));
	
	
	//List<Integer> l=Arrays.asList(20,30,40,12,34); //considered as array, aslist is a part of arrays so it doesnt considered in collections
	//so fixed size, cant add value after that
//	l.add(111);
//	System.out.println(l);
	
	List<Integer> l=new ArrayList(Arrays.asList(20,19,17,30,40,12,34));
	l.add(111);
	l.sort((a,b)->a-b); //sorting using lambda
	System.out.println(l);
	// to remove even elements from collections
	l.removeIf(x->x%2==0);
	System.out.println(l);
	
	//replace all
	l.replaceAll(x->x*3);
	System.out.println(l);
	
	//replace all odd number with 0
	l.replaceAll(x->x%2!=0?0:x);
	System.out.println(l);
	
}
}
