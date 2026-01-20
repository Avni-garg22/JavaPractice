package ArrayList;
import java.util.*;

public class ListIteratorr {
public static void main(String[] args) {
	
	ArrayList a=new ArrayList();
	a.add(10);
	a.add(15);
	a.add(20);
	a.add(25);
	
	
	//listIterator used to iterate in list
	ListIterator i=a.listIterator();
	
	//traversing the elements forward direction
	while(i.hasNext()) {
		System.out.println(i.next());
	}
	
	//checking using hasNext
	ListIterator i2=a.listIterator();
	while(i2.hasNext()) {
		System.out.println(i2.next());
		System.out.println(i2.hasNext());
	}
	
	//traverse the elements backward direction
	//as i reached end becuase of i.next()
	while(i.hasPrevious()) {
		System.out.println(i.previous());
	}
	
	//directly traversing from specific index
	ListIterator i4=a.listIterator(4); //define last index
	while(i4.hasPrevious()) {
		System.out.println(i4.previous());
	}
	
}
}
