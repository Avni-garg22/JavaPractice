package Collections;
import java.util.*;
public class LinkedListPrac {
public static void main(String[] args) {
	LinkedList<Integer> list=new LinkedList<>();
	//Easy to remove from beginning
	//order maintained
	list.add(5);
	list.add(20);
	list.add(25);
	
	if(list.size()>2) {
		list.removeFirst();
	}
	
	System.out.println(list);
}
}
