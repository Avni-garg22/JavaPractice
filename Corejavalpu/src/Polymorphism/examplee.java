package Polymorphism;

public class examplee {
int a=10;
public static void main(String[] args) {
	int a=200;
	System.out.println(a);
	examplee e=new examplee();
	System.out.println(e.a);  //variable shadowing (local is hiding global)
}
}
