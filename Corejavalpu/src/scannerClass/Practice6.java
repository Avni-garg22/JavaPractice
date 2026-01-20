package scannerClass;
import java.util.*;

public class Practice6 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int num=s.nextInt();
	
	if(num>10 && num<20) {
		System.out.println("number is bewteen 10 and 20");
	}
	else
		System.out.println("not between 10 and 20");
}
}
