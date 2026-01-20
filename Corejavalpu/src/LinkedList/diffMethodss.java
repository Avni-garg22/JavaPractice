package LinkedList;
import java.util.*;

public class diffMethodss {
public static void main(String[] args) {
	LinkedList<Integer> l=new LinkedList<>();
	l.add(10);
	l.add(20);
	l.add(30);
	
	
	LinkedList<Integer> l2=new LinkedList<>();
	l2.add(36);
	l2.add(45);
	
	l.addAll(l2);
	System.out.println(l);
	
	//Adding new elements at the beginning
	l.addFirst(134);
	
	//adding at last
	l.addLast(100);
	
	System.out.println(l);
	
	// create another list 
    // and copy the elements
    LinkedList l3 = new LinkedList();
    l3 = (LinkedList)l.clone();
    System.out.println(l3);
}
}
