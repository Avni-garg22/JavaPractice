package LogicalQuestions;
import java.util.*;

public class HappyNum {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	int sum=0;
	
	while(n>0) {    
		int b=n%10;
		sum+=(b*b);
		n/=10;
	}
	int sum1=sum;
	while(sum1>9) {
		int b=sum1%10;
		sum1+=(b*b);
		sum1/=10;
	}
	System.out.println(sum);
}

}
