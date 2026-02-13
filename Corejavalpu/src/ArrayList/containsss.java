package ArrayList;

import java.util.ArrayList;

public class containsss {
public static void main(String[] args) {
	ArrayList al=new ArrayList();
	al.add(10);
	al.add("hai");
	al.add(23);
	
	System.out.println(al.contains(10)); //returns true or false
	System.out.println(al.indexOf(10));
	System.out.println(al.lastIndexOf("hai"));
	System.out.println(al.get(1));
	System.out.println(al.getLast());
	System.out.println(al.getFirst());
	
	al.add(10); //added 10 at 3rd index so it will return last index of that particular value
	System.out.println(al.lastIndexOf(10));
	
	
}
}
