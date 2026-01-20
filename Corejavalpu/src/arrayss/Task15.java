package arrayss;

import java.util.Arrays;

public class Task15 {
public static void main(String[] args) {
	//count frequency of a given element
	
	int[] arr= {1,1,0,2,4,5,0,2,4,2};
	int n=arr.length;
	Arrays.sort(arr);
	
	for(int i=0;i<arr.length;i++) {
		int count=1;
		while(i<n-1 && arr[i]==arr[i+1]) {
			count++;
			i++;
		}
		System.out.println("frequency of"+arr[i]+"="+count);
	}
}
}
