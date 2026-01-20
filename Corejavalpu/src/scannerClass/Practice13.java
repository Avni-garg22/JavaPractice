package scannerClass;
import java.util.*;

public class Practice13 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	String quota=s.nextLine();
	int marks=s.nextInt();
	
	
	if(marks>=90 && quota.equals("sports"))
		System.out.println("Tier-1 seat");
	else if(marks>=90)
		System.out.println("Tier-2 seat");
	else if(marks>=75)
		System.out.println("Tier-3");
	else
		System.out.println("Rejected");
}
}
