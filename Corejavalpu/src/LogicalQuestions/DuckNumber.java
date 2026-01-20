package LogicalQuestions;
import java.util.*;

public class DuckNumber {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	int temp=n;
	boolean check=false;
	while(temp>9) {
		int a=temp%10;
		if(a==0) {
			check=true;
		}
		temp/=10;
	}
	if(check==true)
		System.out.println("Duck number");
	else
		System.out.println("not a Duck number");
}
}
