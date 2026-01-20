package arrayss;
import java.util.*;

public class task6 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int[] arr=new int[5];
	int min=Integer.MAX_VALUE;
	for(int i=1;i<arr.length;i++) {
		arr[i]=s.nextInt();
		if(arr[i]<min) {
			min=arr[i];
		}
	}
	System.out.println(min);
}
}
