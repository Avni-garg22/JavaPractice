package scannerClass;
import java.util.Scanner;

public class decisionPractice1 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int num=s.nextInt();
	if(num%2==0)
		System.out.println("Even");
	else
		System.out.println("Odd");
}
}
