package loops;
import java.util.*;

public class task14 {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("what u want?");
		String select=s.nextLine();
		do {
			System.out.println("Menu: ");
			System.out.println("1. register");
			System.out.println("2. login");
			System.out.println("3. logout");
			System.out.println("what u want?");
			select=s.nextLine();
		}while(!select.equals("logout"));
		System.out.println("Logout seccessfully");
	}

}
