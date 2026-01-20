package ArrayList;

import java.util.ArrayList;
import java.util.ListIterator;

public class previousIteratorr {
public static void main(String[] args) {
	
	ArrayList a=new ArrayList();
	a.add(10);
	a.add(15);
	a.add(20);
	a.add(25);
	
	ListIterator i3=a.listIterator();
	while(i3.hasPrevious()) {
		System.out.println(i3.previous());
	}
	
	ListIterator i2=a.listIterator(4);
	while(i2.hasPrevious()) {
		System.out.println(i2.previous());
	}
	
}
}
