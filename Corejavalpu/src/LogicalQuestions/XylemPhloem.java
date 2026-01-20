package LogicalQuestions;
import java.util.*;

public class XylemPhloem {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	int temp=n;
	int last=n%10;
	int innerSum=0;
	n=n/10;
	while(n>9) {
		int b=n%10;
		innerSum+=b;
		n=n/10;
	}
	int outersum=n+last;
	if(outersum==innerSum)
		System.out.println("Xylem");
	else
		System.out.println("Phloem");
}
}
