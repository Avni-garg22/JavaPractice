package LogicalQuestions;
import java.util.*;

public class Armstrong{
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int temp=n;
		int sum=0;
		
		while(n>0) {
			int a=n%10;
			int prod=1;
			for(int i=1;i<=3;i++) {
				prod*=a;
			}
			sum+=prod;
			n=n/10;
		}
		if(sum==temp)
			System.out.println("Armstrong");
		else
			System.out.println("Not Armstrong");
	}

}
