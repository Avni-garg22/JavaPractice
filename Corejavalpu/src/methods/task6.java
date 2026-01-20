package methods;

public class task6 {
	public static void main(String[] args) {
		salary(10000);
		salary(1000,15000);
	}
	public static void salary(int a) {
		int gst=17;
		System.out.println(a+gst);
	}
	public static void salary(int a, int b) {
		int gst=20;
		System.out.println(a+b+gst);
	}
}
