package scannerClass;
import java.util.*;

public class Practice11 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	String password=s.nextLine();
	int len=password.length();
	if(len>=10) {
		System.out.println("Strong");
	}
	else if(len<9 && len>6)
		System.out.println("medium");
	else
		System.out.println("Weak");
}
}
