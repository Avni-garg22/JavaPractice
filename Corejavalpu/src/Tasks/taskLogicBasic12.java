package Tasks;

public class taskLogicBasic12 {
	public static void main(String[] args) {
		int n=2234;
		int sum=0;
		while(n>0) {
			int a=n%10;
			sum+=a;
			n/=10;
		}
		System.out.println(sum);
	}
}
