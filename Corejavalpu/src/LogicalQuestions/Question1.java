package LogicalQuestions;
import java.util.*;

public class Question1 {
	public static void main(String[] args) {
		System.out.println("Hello World");
		natural();
		vote();
		positiveNegative() ;
		operations();
		 evenOdd();
		 grading();
		 roundOff();
	}
	
	public static void natural() {
		//print n natural numbers
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		for(int i=1;i<=n;i++) {
			System.out.println(i);
		}
		
	}
	
	public static void vote() {
		//create a voting system program
		Scanner s=new Scanner(System.in);
		int age=s.nextInt();
		
		System.out.println(age>18?"vote":"no vote");
		
	}
	
	public static void positiveNegative() {
		//if a numbers is positive or negative
		Scanner s=new Scanner(System.in);
		int num=s.nextInt();
		
		if(num>0)
			System.out.println("Positive");
		else
			System.out.println("Negative");
}
	
	public static void operations() {
		//basic arithmetic operations
int a=10;
int b=20;
System.out.println(a+b);
System.out.println(a*b);
System.out.println(a/b);
System.out.println(a%b);
	}
	
	public static void evenOdd() {
		//even or odd
		Scanner s=new Scanner(System.in);
		int N=s.nextInt();
		if(N%2==0) {
			System.out.println("Even");
		}
		else
			System.out.println("Odd");
	}
	
	public static void grading() {
		//Implement a grading scheme for students
		Scanner s=new Scanner(System.in);
		for(int i=0;i<10;i++) {
			int m=s.nextInt();
			if(m>=50)
				System.out.println("A");
			else if(m<50 && m>=40)
				System.out.println("B");
			else if(m<40 && m>30)
				System.out.println("c");
			else 
				System.out.println("Fail");
		}
	}
	
	public static void roundOff() {
		Scanner s=new Scanner(System.in);
		double n=s.nextDouble();
		
		System.out.println(Math.round(n));
		
	}
	
}
