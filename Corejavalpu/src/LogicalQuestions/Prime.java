package LogicalQuestions;
import java.util.*;

public class Prime {
public static void main(String[] args) {
	//prime check in a range - optimal approach underroot i . so sqaured j and underrrot i in nesterd for 
	System.out.println("enter number need to check");
	Scanner s=new Scanner(System.in);
	int n1=s.nextInt();
	int n2=s.nextInt();
	for(int i=n1;i<=n2;i++) {
		int count=2;
		for(int j=2;j*j<=i;j++) {
			if(i%j==0) {
				count++;
			}
	
		}
		if(count==2) {
			System.out.println(i+" is Prime");
		}
		else
			System.out.println(i+" is not prime");
		
	}
}
}
