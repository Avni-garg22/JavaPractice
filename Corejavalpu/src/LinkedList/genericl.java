package LinkedList;
import java.util.*;

public class genericl {
public static void main(String[] args) {
	LinkedList<String> l=new LinkedList<>();
	l.add("10");
	l.add("Avi");
	l.add(null);
	l.add("2334");
	l.add(1, "For"); //inserting at particular index
	System.out.println(l);
	
	//LinkedList nodes cannot be accessed directly by index;
	//elements must be accessed by traversing from the head.
	
	
	//With the help of the set() method, we can update an element in a LinkedList.
	l.set(1, "Geeks");
	System.out.println("Updated LinkedList " + l);
	
	//remove
	 l.remove(2);
     System.out.println("After the Index Removal " + l);

     l.remove("Geeks");

     System.out.println("After the Object Removal "+ l);
                        
}
}
