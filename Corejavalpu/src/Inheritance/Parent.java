package Inheritance;
//inheritance w.r to static members
public class Parent {
static int a=10;
static void demo() {
	System.out.println("from Parent class");
}

static {
	System.out.println("hi");
	a=100;
	System.out.println(a+a);
}
}
