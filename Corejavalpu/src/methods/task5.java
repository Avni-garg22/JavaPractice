package methods;

public class task5 {
	public static void main(String[] args) {
		bill(1000);
		bill(1000,15000);
	}
	public static void bill(int a) {
		int gst=17;
		System.out.println(a+gst);
	}
	public static void bill(int a, int b) {
		int gst=20;
		System.out.println(a+b+gst);
	}

}
