package arrayss;
import java.util.*;

public class Task1 {
public static void main(String[] args) {
	int[] n={1,2,3,4,5};
	for(int i=0;i<n.length;i++) {
		System.out.println(n[i]);
	}
	user() ;
}

public static void user() {
	Scanner s=new Scanner(System.in);
	int[] arr=new int[6];
	
	for(int i=0;i<arr.length;i++) {
		arr[i]=s.nextInt();
	}
	
	for(int i=0;i<arr.length;i++) {
		System.out.println(arr[i]);
	}
}
}
