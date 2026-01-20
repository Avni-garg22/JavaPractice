package ArrayList;
import java.util.*;

public class GenericExample {
public static void main(String[] args) {
	ArrayList<Integer> al=new ArrayList<>();
	al.add(10);
	// al.add("hi"); //error because not integer
	al.add(25);
	al.add(0);
	al.add(100);
	System.out.println(al);
	
	al.addFirst(11); //add at first
	al.addLast(17);  //add at last
	System.out.println(al);
	
	//String type
	ArrayList<String> al1=new ArrayList<>();
	al1.add("Blue");
	al1.add("Black");
	al1.add("Green");
	al1.add("Red");
	al1.addFirst("avi");
	System.out.println(al1);
	
	//for each loop: var will store ref. of array/colllection
	// for(datatype var: collection/Array)
	
	for(String s: al1) {
		System.out.println(al1.indexOf(s)+":"+ s);
	}
}
}
