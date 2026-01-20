package LogicalQuestions;
import java.util.*;

public class SmallestNum {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	int temp=n;
	int min=9;
	while(temp>0) {
		int a=temp%10;
		if(a<min)
			min=a;
		temp/=10;
	}
	System.out.println(min);
}
}
