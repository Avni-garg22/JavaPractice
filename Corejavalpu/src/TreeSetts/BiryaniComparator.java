package TreeSetts;

import java.util.*;

public class BiryaniComparator implements Comparator<Biryani>{
	
	public int compare(Biryani b, Biryani b2) {
		if(b.price==b2.price) {
			return b.id-b2.id;
		}
		return b.price-b2.price;
	}
} 


