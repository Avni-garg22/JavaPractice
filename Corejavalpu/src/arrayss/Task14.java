package arrayss;
import java.util.*;

public class Task14 {
public static void main(String[] args) {
	//two pointer
	int[] arr= {1,2,0,4,0,5,0};
	int j=0;
	int temp=0;
	for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
				temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				j++;
			}
		}
	System.out.println(Arrays.toString(arr));
	pos();
	
		}

public static void pos() {
	//with the help of pos variable(ist store nonzero then zero
	
	int[] arr= {1,2,0,4,0,5,0};
	int pos=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
				arr[pos]=arr[i];
			    pos++;
			}
		}
		
		for(int s=pos;s<arr.length;s++) {
			arr[s]=0;
		}
		System.out.println(Arrays.toString(arr));
}
	}

