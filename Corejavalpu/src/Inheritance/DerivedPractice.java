package Inheritance;

public class DerivedPractice extends Base{
public static void main(String[] args) {
	Base.demo();
	Derived.test();
	//now parent will not load again
	Base.demo();
}
}
