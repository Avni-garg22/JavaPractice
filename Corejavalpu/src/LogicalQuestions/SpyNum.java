package LogicalQuestions;
import java.util.*;

public class SpyNum {
public static void main(String[] args) {
	//spy number  when sum nd product for number is same
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	int sum=0;
	int prod=1;
	while(n>0) {
		int a=n%10;
		sum+=a;
		prod*=a;
		n=n/10;
	}
	if(sum==prod)
		System.out.println("spy number");
	else
		System.out.println("not a spy number");
}
}
