package overloading;

public class task1 {
	public static void main(String[] args) {
		System.out.println("hiiiii....");
	   main();
	}
public static void main() {
	String[] a= {"hee","hello"};
	for (int i = 0; i < a.length; i++) {
        System.out.println(a[i] + " ");
    }
	main(a);
}

}