package DSA;
import java.util.*;

public class Pallindrome {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	int prod=0;
	int temp=n;
	
	while(n>0) {
		prod=prod*10+n%10;
		n=n/10;
	}
	
	if(temp==prod)
		System.out.println("yes!");
	else 
		System.out.println("No!");
}
}
