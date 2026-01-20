package DSA;
import java.util.*;

public class Prime {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	boolean b=false;
	if( n==1 || n<=0)
		return;
	for(int i=2;i*i<=n;i++) {
		if(n%i==0)
			b=true;
	}
	
	if(b==true)
		System.out.println("not prime!");
	else
		System.out.println("Prime");
}
}
