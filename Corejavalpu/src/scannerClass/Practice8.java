package scannerClass;
import java.util.*;

public class Practice8 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int bal=s.nextInt();
	int amt=s.nextInt();
	if(bal>=amt && amt%100==0) {
		System.out.println("withrawal");
	}
	else
		System.out.println("No withrawal");
}
}
