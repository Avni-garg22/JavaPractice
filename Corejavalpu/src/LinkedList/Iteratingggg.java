package LinkedList;

import java.util.LinkedList;

public class Iteratingggg {
	public static void main(String[] args) {
		LinkedList<String> l=new LinkedList();
		l.add("greeks");
		l.add("for");
		l.add("geeks");
		
		System.out.println(l);
		
		// Using the Get method and the for loop 
	        for (int i = 0; i < l.size(); i++) { 
	  
	            System.out.print(l.get(i) + " "); 
	        } 
	  
	        System.out.println(); 
	  
	        // Using the for each loop 
	        for (String str : l) 
	            System.out.print(str + " "); 
				
	}
}
