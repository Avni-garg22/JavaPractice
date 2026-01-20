package LogicalQuestions;
import java.util.*;

public class HCF {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int n1=s.nextInt();
	int n2=s.nextInt();
	int a=n1<n2?n1:n2;
	for(int i=a;i>=1;i--) {
		if(n1%i==0 && n2%i==0) {
			System.out.println("greatest common factor" + i);
		break;
		}
	}
}
}
