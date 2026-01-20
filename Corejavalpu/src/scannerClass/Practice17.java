package scannerClass;
import java.util.*;

public class Practice17 {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		String input=s.nextLine();
		int a=10,b=2;
		
		switch(input) {
		case "Add": System.out.println(a+b);
		break;
		case "Subtract": System.out.println(a-b);
		break;
		case "Multiply": System.out.println(a*b);
		break;
		case "Divide": System.out.println(a/b);
		break;
		}
	}

}
