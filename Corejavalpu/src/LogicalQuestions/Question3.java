package LogicalQuestions;

public class Question3 {
	public static void main(String[] args) {
		//minimum of odd indexed elements
		int arr[]= {1,2,1,13,4,5,7};
		int n=arr.length;
		int min=Integer.MAX_VALUE;
		for(int i=1;i<n;i+=2) {
			if(arr[i]<min)
				min=arr[i];
		}
			System.out.println(min);	
	}

}
