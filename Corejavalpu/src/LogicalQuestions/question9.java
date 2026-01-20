//factor of given number
//sum of factor
//product of factor
package LogicalQuestions;
import java.util.*;

public class question9 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	int sum=0;
	int prod=1;
	
	for(int i=1;i<=n;i++) {
		if(n%i==0) {
			System.out.println(i);
			sum+=i;
			prod*=i;
		}
	}
	System.out.println("SUM OF FACTOR:" + sum);
	System.out.println("PRODUCT OF FACTOR:" + prod);
}
}
