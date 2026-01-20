package arrayss;
import java.util.*;

public class Task11 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int a[]=new int[6];
	System.out.println("give array values: ");
	for(int i=0;i<a.length;i++) {
		a[i]=s.nextInt();
		if(a[i]<0)
			a[i]=0;
	}
	for(int i=0;i<a.length;i++) {
		System.out.println(a[i]);
	}
}
}
