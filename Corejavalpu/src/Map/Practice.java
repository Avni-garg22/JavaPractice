package Map;
import java.util.*;

public class Practice {
public static void main(String[] args) {
	Map<Integer,String> h=new HashMap<>();
	h.put(5, "palak");
	h.put(1, "Avi");
	h.put(2, "Srihti");
	h.put(4, "palak");
	h.put(4,"wow");
	h.put(3, "palak");
	h.remove(5);
	System.out.println(h);
	
	Map<String,Double> h1=new LinkedHashMap<>();
	h1.put("palak",2.0);
	h1.put("Avi",1.2);
	h1.put( "Srihti",3.5);
	h1.put("palak",4.6);
	h1.put("wow",3.4);
	h1.put("palak",0.0);
	System.out.println(h1);
	h1.remove("palak");
	h1.replace("Avi",1.2,1.4);
	System.out.println(h1);
}
}
