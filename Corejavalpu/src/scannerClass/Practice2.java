package scannerClass;
import java.util.Scanner;

public class Practice2 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int num=s.nextInt();
	if(num>0)
		System.out.println("positive");
	else
		System.out.println("Negative");
}
}
