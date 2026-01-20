package arrayss;
import java.util.*;
public class Taskk5 {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int arr[]=new int[5];
		int max=Integer.MIN_VALUE;
		for(int i=1;i<arr.length;i++) {
			arr[i]=s.nextInt();
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		System.out.println(max);

	}

}
