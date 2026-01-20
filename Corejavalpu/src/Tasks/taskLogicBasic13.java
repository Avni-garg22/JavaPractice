package Tasks;

public class taskLogicBasic13 {
	public static void main(String[] args) {
		int N=1234;
		int prod=1;
		while(N>0) {
			int a=N%10;
			prod*=a;
			N/=10;
		}
		System.out.println(prod);
	}
}
