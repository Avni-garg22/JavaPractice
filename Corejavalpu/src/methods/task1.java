package methods;
import java.util.Scanner;

public class task1 {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		String input=s.nextLine();
		if(input.equals("login"))
		display();
	}
	
	public static void display() {
		System.out.println("Welcome");
	}

}
