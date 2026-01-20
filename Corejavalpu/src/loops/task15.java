package loops;
import java.util.*;

public class task15 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int otp=s.nextInt();
	System.out.println("enter otp");
	int inputt=s.nextInt();
	int count=0;
	
		while(inputt!=otp && count<4) {
			System.out.println("enter otp");
			 inputt=s.nextInt();
			 count++;
		}
	}
}

