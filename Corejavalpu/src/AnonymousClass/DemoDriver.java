package AnonymousClass;
import java.util.*;
public class DemoDriver {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("enter two no. ");
	int n1=s.nextInt();
	int n2=s.nextInt();
	int a=10,b=89;
	
	//anonymous class
	Demo d=new Demo() {
		public int add(int a, int b) {
			System.out.print("Addition value: ");
			return a+b;
		}
		
		public void even(int n1,int n2) {
			for(int i=n1;i<n2;i++) {
				if(i%2==0) {
					System.out.print(i +" ");
				}
			}
		}
		
	};
	
	System.out.println(d.add(a, b));
	d.even(n1, n2);
}
}
