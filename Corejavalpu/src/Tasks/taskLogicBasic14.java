package Tasks;

public class taskLogicBasic14 {
	public static void main(String[] args) {
		int N=11223;
		int rev=0;
		while(N>0) {
			int a=N%10;
			rev=rev*10+a;
			N/=10;
		}
		System.out.println(rev);
	}
}
