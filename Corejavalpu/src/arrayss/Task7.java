package arrayss;
import java.util.*;

public class Task7 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int arr[]=new int[6];
	int countEven=0;
	int countOdd=0;
	
	for(int i=0;i<arr.length;i++) {
		arr[i]=s.nextInt();
		if(arr[i]%2==0)
			countEven++;
		else
			countOdd++;
	}
	System.out.println("even numbers: "+countEven);
	System.out.println("odd numbers: "+ countOdd);
}
}
