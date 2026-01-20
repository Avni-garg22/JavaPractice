package loops;
import java.util.*;

public class task9 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("enter password");
	String pin=s.nextLine();
	
	while(!pin.equals("123") ){
		System.out.println("enter password");
		pin=s.nextLine();
	}
	System.out.println("Access granted");
}
}
