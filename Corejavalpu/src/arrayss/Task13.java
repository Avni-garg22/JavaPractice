package arrayss;
import java.util.*;

public class Task13 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int[] arr= {1,2,5,6,7,8,9};
	int n=s.nextInt();
	for(int i=0;i<arr.length;i++) {
		if(arr[i]==n)
			System.out.println("no. is present");
	}
	
}
}
