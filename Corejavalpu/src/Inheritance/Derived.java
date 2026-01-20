package Inheritance;

public class Derived extends Base {
	//static initializer
	static {
		System.out.println("Child is loaded");
	}
	//static method
	static void test() {
		System.out.println("from Child demo");
	}
	public static void main(String[] args) {
		//when we call parent member ist
		Base.demo();
		//call the child member ist
		Derived.test(); //first parent loaded then 
		//call the child ist then parent 2nd 
		Derived.test();
		Base.demo();
		
	}
}
