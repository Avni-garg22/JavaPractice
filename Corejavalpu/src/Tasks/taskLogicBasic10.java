package Tasks;

public class taskLogicBasic10 {
	public static void main(String[] args) {
		int n=1234;
		int count=0;
		while(n>0) {
			int a=n%10;
			count+=1;
			n=n/10;
		}
		System.out.println(count);
	}
}
