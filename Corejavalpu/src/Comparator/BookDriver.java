package Comparator;
import java.util.*;
public class BookDriver{
public static void main(String[] args) {
	ArrayList<Book> al=new ArrayList<>();
	al.add(new Book("The Alchemist", "Paulo Coelho", 299.0));
	al.add(new Book("harry potter", "J.K. Rowling", 399.0));
	al.add(new Book("1984", "George Orwell", 199.0));
	al.add(new Book("Clean Code", "Robert C. Martin", 499.0));
	al.add(new Book("The Pragmatic Programmer", "Andrew Hunt", 450.0));
	
	for(Book b:al) {
		System.out.println(b);
	}
	
	Collections.sort(al,new BookTitleComparator());
	
	System.out.println(" ");
	System.out.println(" After Sorting Title: ");
	for(Book b:al) {
		System.out.println(b);
	}
	System.out.println(" After Sorting Price: ");
	Collections.sort(al,new BookPriceComparator());
	for(Book b2:al) {
		System.out.println(b2);
	}
}
}

