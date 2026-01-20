package arrayss;
import java.util.*;

public class Task8 {
public static void main(String[] args) {
int arr[]=new int[5];
Scanner s=new Scanner(System.in);
for(int i=0;i<arr.length;i++) {
	arr[i]=s.nextInt();
}
System.out.println("Elements at even indexes are: ");
for(int i=0;i<arr.length;i++) {
	if(i%2==0)
		System.out.println(arr[i]);
}
}
}
