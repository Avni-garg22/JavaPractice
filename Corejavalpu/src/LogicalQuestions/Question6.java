package LogicalQuestions;

public class Question6 {
	public static void main(String[] args) {
		//average of first half elements
		int arr[]= {1,2,3,4,56,8};
		int n=arr.length;
		int sum=0;
		for(int i=0;i<n/2;i++) {
			sum+=arr[i];
		}
		System.out.println(sum/(n/2));
		
	}

}
