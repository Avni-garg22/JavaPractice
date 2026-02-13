package TreeSetts;
import java.util.*;

public class BiryaniDriver {
public static void main(String[] args) {
	TreeSet<Biryani> t=new TreeSet<>(new BiryaniComparator());
	t.add(new Biryani(10,"chicken",100));
	t.add(new Biryani(11,"veg",120));
	t.add(new Biryani(17,"hyderabadi",150));
	t.add(new Biryani(12,"mutton",100));
	
	List<Biryani> l=new ArrayList<>(t);
	
	for(Biryani i:l) {
		System.out.println(i);
	}
	
	//comparator2
	TreeSet<Biryani> t2 = new TreeSet<>(new BiryaniComparator2());
	t2.addAll(t);
	
	System.out.println(t2);
}

}
