package LogicalQuestions;
import java.util.*;

public class Composite {
public static void main(String[] args) {
	System.out.println(" Enter a number");
	Scanner s=new Scanner(System.in);
	int n1=s.nextInt();
	int n2=s.nextInt();
	for(int i=n1;i<=n2;i++) {
		int count=2;
		if(i==0||i==1) {
			System.out.println("not composite");
		}
		for(int j=2;j*j<=i;j++) {
			if(i%j==0)
			count++;
			
		}
		if(count>2) {
			System.out.println(i+ "is composite");
		}
	}
	
}
}
