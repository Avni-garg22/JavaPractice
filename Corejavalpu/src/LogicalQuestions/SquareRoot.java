package LogicalQuestions;
import java.util.*;

public class SquareRoot {
	//direct function
		public static void func() {
			Scanner s=new Scanner(System.in);
			int n=s.nextInt();
			System.out.println(Math.sqrt(n));
		}
		
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int i=1;
		while(i*i<=n) {
			i++;
		}
		System.out.println("square root(integer part) :"+ (i-1));
		
		search();
		func();
	}
	
	//other method (optimal: binary search)----*****
	public static void search() {
		Scanner s=new Scanner(System.in);
		double n=s.nextDouble();
		double low=0, high=n,ans=0;
		while(low<=high) {
			double mid=(low+high)/2;
			if((long) mid*mid <= n) {
				ans=mid;
				low=mid+1;
			}else {
				high=mid-1;
			}
		}
		System.out.println("square root:"+ans);
	}
	
	

}
