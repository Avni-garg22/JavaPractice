package LogicalQuestions;
import java.util.*;

public class PrimeDigNum {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	int temp=n;
	while(temp>0) {
		int a=temp%10;
		boolean count=true;
		for(int i=2;i*i<=a;i++) {
			if(a%i==0) {
			 count=false;
			 break;
			}
		}
	if(count==true && a!=1 && a!=0)
		System.out.println(a +" is prime");
	temp/=10;
	}
}
}
