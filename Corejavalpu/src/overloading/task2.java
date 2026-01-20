package overloading;

public class task2 {
public static void main(String[] args) {
	System.out.println("hiiiii....");
	   main(10,20);
	   main('K');
}
public static void main(int a,int b) {
System.out.println(a+b);
}
public static void main(char c) {
System.out.println(c);

}
}
