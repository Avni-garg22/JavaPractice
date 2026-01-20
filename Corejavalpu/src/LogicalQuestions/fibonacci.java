package LogicalQuestions;

public class fibonacci {
public static void main(String[] args) {
	int n=8;
	int a=0;
	System.out.println(a);
	int b=1;
	System.out.println(b);

	for(int i=0;i<5;i++) {
		int c=a+b;
		a=b;
		b=c;
		System.out.println(b);
		
	}
}
}
