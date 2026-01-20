package LogicalQuestions;

public class Question4 {
public static void main(String[] args) {
	//max of first half elements
	int arr[]= {1,2,8,9,7,6,4};
	int n=arr.length;
	int max=Integer.MIN_VALUE;
	for(int i=0;i<n/2;i++) {
		if(arr[i]>max)
			max=arr[i];
	}
	System.out.println(max);
}
}
