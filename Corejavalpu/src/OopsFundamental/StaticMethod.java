package OopsFundamental;

public class StaticMethod {
	static int a;
public static void demo() {
	System.out.println(a);
}
public static void main(String[] args) {
	demo();
	StaticMethod.demo();
	StaticMethod s=new StaticMethod();
	s.demo();
}
}
