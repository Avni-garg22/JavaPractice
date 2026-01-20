package arrayss;
import java.util.*;

public class task3 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int[] arr=new int[5];
	int sum=0;
	for(int i=0;i<arr.length;i++) {
		arr[i]=s.nextInt();
		sum+=arr[i];
	}
	System.out.println(sum);
}
}
