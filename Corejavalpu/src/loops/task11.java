package loops;
import java.util.*;

public class task11 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Menu:");
	System.out.println("1. Food");
	System.out.println("2. Drinks");
	System.out.println("3. Sweet dish");
	System.out.println("4. exit");
	System.out.println("enter what to choose");
	String menu=s.nextLine();
	while(!menu.equals("Exit")){
		System.out.println("enter what to choose");
		menu=s.nextLine();
	}
	System.out.println("out of menu");
}
}
