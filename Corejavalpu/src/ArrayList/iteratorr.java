package ArrayList;
import java.util.*;

public class iteratorr {
public static void main(String[] args) {
	ArrayList a=new ArrayList();
	a.add(10);
	a.add(15);
	a.add(20);
	a.add(25);
	System.out.println(a);
	
	Iterator i=a.iterator(); // return iterator ref. 
	System.out.println(i.next()); //pointer will move
	System.out.println(i.next());
	System.out.println(i.next());
	System.out.println(i.next());
	//System.out.println(i.next()); //NoSuchE55lementException
	
	
	//hasNext will check whether we have element next or not( true or false)
	//with iterator method we traverse forward direction 
	Iterator i1=a.iterator(); 
	while(i1.hasNext()) {
		System.out.println(i1.next());
		System.out.println(i1.hasNext());
	}
	
}
}
