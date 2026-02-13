package Comparator;
import java.util.*;
public class BookPriceComparator implements Comparator<Book>{
public int compare(Book b1,Book b2) {
	return Double.compare(b1.getPrice(), b2.getPrice());
}
}
