package loops;
import java.util.Scanner;

public class Practice1 {
	public static void main(String[] args) {
Scanner s=new Scanner(System.in);
char c;

do {
	System.out.println("Welcome");
	System.out.println("want to welcome again tell 'Y' or 'N'");
	c=s.next().charAt(0);
	
}while(c=='Y');
}
}
