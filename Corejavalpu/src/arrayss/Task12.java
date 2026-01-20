package arrayss;

public class Task12 {
public static void main(String[] args) {
	int sum=0;
	int[] arr= {1,2,3,4,5,6,7};
	for(int i=0;i<arr.length;i++) {
		sum+=arr[i];
	}
	System.out.println(sum/2);
}
}
