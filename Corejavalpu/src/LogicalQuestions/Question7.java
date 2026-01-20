package LogicalQuestions;

public class Question7 {
public static void main(String[] args) {
	//swapping
	int a=10;
	int b=20;
			System.out.println("a:"+a);
	System.out.println("b:"+b);
	int temp=a;
	a=b;
	b=temp;
	System.out.print("after swap-> ");
	System.out.println("a:"+a+" b:"+b);
	
	// swap with help of xor 
	System.out.println();
	int c=20;
	int d=10;
	System.out.println("without swap->"+" a:"+a +" b: "+b);
	a=a^b;
	b=a^b;
	a=a^b;
	System.out.println("with xor");
	System.out.println("after swap->"+" a:"+a +" b: "+b);
}
}
