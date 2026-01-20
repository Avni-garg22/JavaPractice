package LogicalQuestions;
import java.util.*;

public class LargestNum {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	int temp=n;
	int max=0;
	while(temp>0) {
		int a=temp%10;
		if(a>max)
			max=a;
		temp/=10;
	}
	System.out.println(max);
}
}
