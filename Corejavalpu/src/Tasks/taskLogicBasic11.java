package Tasks;

public class taskLogicBasic11 {
	public static void main(String[] args) {
		int n=2234;
		while(n>=10) {
			n=n/10;
		}
		if(n%2==0)
			System.out.println("even");
		else
			System.out.println("odd");
	}
}
