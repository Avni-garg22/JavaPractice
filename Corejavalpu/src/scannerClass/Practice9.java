package scannerClass;
import java.util.Scanner;

public class Practice9 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int marks=s.nextInt();
	long inc=s.nextLong();
	
	if(marks>=85 && inc<=300000)
		System.out.println("Scholarship willl be given");
	else
		System.out.println("No Scholarship");
}
}
