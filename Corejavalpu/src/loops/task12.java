package loops;
import java.util.*;

public class task12 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int n=0;
	int sum=0;
	for(int i=1;i<6;i++) {
		n=s.nextInt();
		sum=sum+n;
	}
	System.out.println(sum);
}
}
