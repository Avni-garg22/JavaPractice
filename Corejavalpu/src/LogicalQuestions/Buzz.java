package LogicalQuestions;
import java.util.*;

public class Buzz {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	if(n%10==7 || n%7==0) 
		System.out.println("buzz");
	else
			System.out.println("not buzz");
	
	
}
}
 