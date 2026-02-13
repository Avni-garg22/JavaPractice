package Collections;
import java.util.*;
public class ArrayListt {
//Dynamic size
//Allows duplicates
//Order maintained
public static void main(String[] args) {
	ArrayList<String> ar=new ArrayList<>();
	ar.add("Smith");
	ar.add("Allen");
	ar.add("John");
	ar.add("King");
	ar.add("Tyler");
	
System.out.println(ar);
	
	ar.remove(2);
	
System.out.println(ar);
}
}
