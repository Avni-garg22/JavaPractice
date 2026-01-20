package loops;
import java.util.*;

public class task13 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter balance");
	int amount=s.nextInt();
	System.out.println("enter how much money u want to transfer? ");
	int transaction=s.nextInt();
	while(amount!=0) {
		amount=amount-transaction;
		System.out.println("Amount left: "+amount);
		System.out.println("How much money u want to transfer?");
		transaction=s.nextInt();
	}
	System.out.println("Empty wallet");
}
}
