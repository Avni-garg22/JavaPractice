package Collections;
import java.util.*;

public class ArrayListPrac {
ArrayList<ArrayListPracProduct> al=new ArrayList<>();

public void addProduct(ArrayListPracProduct p) {
	al.add(p);
}

public void removeProduct(ArrayListPracProduct p) {
	
	 if (al.remove(p)) {
         System.out.println("Item removed successfully");
     } else {
         System.out.println("Item not removed from the cart");
     }
}

public void displayCart() {
	 System.out.println(al);
}
}
