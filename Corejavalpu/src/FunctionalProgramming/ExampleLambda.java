package FunctionalProgramming;

public class ExampleLambda {
public static void main(String[] args) {
	
	//functional interface can only have one abstract method only then we can use lambda expression
	
//no arg with void
//	LamdaCalci c=()->System.out.println("hello");
//	c.add();
	
//	LamdaCalci c1=()->"hello....!";
//	System.out.println(c1.demo());
	
	//1 argument with void
	LamdaCalci c=(x)->System.out.println(x);
	c.test(4);
}
}
