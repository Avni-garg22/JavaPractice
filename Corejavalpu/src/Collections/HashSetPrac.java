package Collections;
import java.util.*;
public class HashSetPrac {
public static void main(String[] args) {
	HashSet<Integer> set=new HashSet<>();
	//no duplicates
	//no order guarantee
	set.add(1);
	set.add(20);
	set.add(80);
	System.out.println(set);
}
}
