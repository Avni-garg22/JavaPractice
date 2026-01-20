package arrayss;
import java.util.*;

public class Task10 {
public static void main(String[] args) {
	int arr[] =new int[5];
	Scanner s=new Scanner(System.in);
	int sum=0,oddSum=0;
	for(int i=0;i<arr.length;i++) {
		arr[i]=s.nextInt();
		if(arr[i]%2==0)
			sum+=arr[i];
		else
			oddSum+=arr[i];
	}
	System.out.println("Even sum: "+ sum);
	System.out.println("Odd sum: "+oddSum);
}
}
