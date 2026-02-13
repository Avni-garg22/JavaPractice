package Collections;

public class ArrayListPracDriver {
public static void main(String[] args) {
	ArrayListPrac a=new ArrayListPrac();
	a.addProduct(new ArrayListPracProduct( 1, "Milk"));
	a.addProduct(new ArrayListPracProduct( 2, "Tea"));
	a.addProduct(new ArrayListPracProduct( 3, "Biscuit"));
	a.addProduct(new ArrayListPracProduct( 4, "Coffee"));
	a.addProduct(new ArrayListPracProduct( 5, "Chocolate"));
	
	a.displayCart();
	
	a.removeProduct(new ArrayListPracProduct(1,"Milk"));
	a.displayCart();
	
	a.removeProduct(new ArrayListPracProduct(3,"Honey"));
	a.displayCart();
}
}
