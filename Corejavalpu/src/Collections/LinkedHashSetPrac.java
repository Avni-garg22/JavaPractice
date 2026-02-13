package Collections;
import java.util.*;

public class LinkedHashSetPrac {
public static void main(String[] args) {
	HashSet<Integer> h=new LinkedHashSet<>();
	//no duplicated and order maintained
	h.add(10);
	h.add(20);
	h.add(1);
	
	System.out.println(h);
}
}
