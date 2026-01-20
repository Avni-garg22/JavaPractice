package Inheritance;

public class Student1 extends Person1{
static String name="Dinga";
int price=20;
public static void main(String[] args) {
	System.out.println(name); //child name will be printed becz of variable shadowing
	//System.out.println(super.name); //dont work for static context
	Student1 s=new Student1();
	s.display();
	System.out.println(s.price);
	
}

void display() {
System.out.println(name);
System.out.println(super.name);
System.out.println(price); //in non static method we can use non-static and static data members directly
System.out.println(super.price);
}
}
