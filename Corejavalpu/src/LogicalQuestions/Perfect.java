package LogicalQuestions;
import java.util.*;

public class Perfect {
public static void main(String[] args) {
	//when a number is perfect number? means sum of all factor = number
	//prime or composite 
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	int sum=0;
	for(int i=1;i<n;i++) {
		if(n%i==0) {
			sum+=i;
		}
	}
	if(sum==n)
		System.out.println("perfect number");
	else
		System.out.println("not a perfect");
prime();
	
}

public static void prime() {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	int count=0;
	for(int i=1;i<=n;i++) {
		if(n%i==0) {
			count++;
		}
	}
	if(count>2) {
		System.out.println("composite");
	}if(n==0 || n==1) {
		System.out.println("Neither prime nor composite");
	}
	else
		System.out.println("Prime");
}
}
