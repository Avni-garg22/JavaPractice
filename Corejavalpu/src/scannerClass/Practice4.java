package scannerClass;
import java.util.*;

public class Practice4 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int num=s.nextInt();
	
	if(num%5==0 && num%3==0)
		System.out.println("Condition matched");
	else
		System.out.println("not matched condition");
}
}
