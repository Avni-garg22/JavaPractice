package LogicalQuestions;

public class Question5 {
public static void main(String[] args) {
	//max of last half elements
	int arr[]= {1,2,8,9,7,6,4};
	int n=arr.length;
	int max=Integer.MIN_VALUE;
	for(int i=n/2;i<n-1;i++) {
		if(arr[i]>max)
			max=arr[i];
	}
	System.out.println(max);
}
}