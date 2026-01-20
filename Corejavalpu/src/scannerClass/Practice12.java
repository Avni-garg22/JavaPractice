package scannerClass;
import java.util.*;

public class Practice12 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int age=sc.nextInt();
	
	if(age>60)
		System.out.println("Rs.150");
	else if(age<60 && age>12)
		System.out.println("rs. 200");
	else
		System.out.println("rs.100");
}
}
