package LogicalQuestions;
import java.util.*;
public class Neon {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	int a=n*n;
	int sum=0;
	while(a>0) {
		int b=a%10;
		sum+=b;
		a=a/10;
	}
	if(sum==n)
		System.out.println("neon");
	else
		System.out.println("no");
}
}
