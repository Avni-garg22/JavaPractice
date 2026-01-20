package methods;

public class task8 {
public static void main(String[] args) {
	perform(10,20);
	perform(10,20,30);
	perform(10.2,20.6);
}
public static void perform(int a,int b) {
	System.out.println(a+b);
}
public static void perform(int a,int b, int c) {
	System.out.println(a+b+c);
}
public static void perform(double a,double b) {
	System.out.println(a+b);
}
}
