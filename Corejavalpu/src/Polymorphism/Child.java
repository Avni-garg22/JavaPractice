package Polymorphism;

public class Child extends Parent{
	int a=11;
	static int b=123;
static void demo() {
	System.out.println("child......");
}

void demo1() {
	System.out.println(a+b);
}

public static void main(String[] args) {
	Child c=new Child();
	c.display();
	
}

void display() {
	demo();
	super.demo(); //method shadowing so used super
	demo1();
	super.demo1(); //variable shadowing
}
}
