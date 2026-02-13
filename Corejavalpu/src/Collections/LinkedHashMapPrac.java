package Collections;
import java.util.*;

public class LinkedHashMapPrac {
public static void main(String[] args) {
	HashMap<Integer,String> h=new LinkedHashMap<>();
	//Order preserved
	//keys can be null
	h.put(1, "Avi");
	h.put(2, "Shubhi");
	h.put(3, "Shubhii");
	h.put(4, "Shubhi");
	h.put(6, "Avi");
	h.put(null, "Shubhi");
	System.out.println(h);
}
}
