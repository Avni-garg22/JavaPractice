package LogicalQuestions;

public class Question2 {
public static void main(String[] args) {
	//minimum of even indexed elements
	int min=Integer.MAX_VALUE;
	int arr[]= {1,2,3,6,4,5,10};
	int n=arr.length;
	for(int i=0;i<n;i+=2) {
			if(arr[i]<min)
				min=arr[i];
		
	}
	System.out.println(min);
}
}
