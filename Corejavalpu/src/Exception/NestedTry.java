package Exception;

public class NestedTry {
public static void main(String[] args) {
	try {
		System.out.println("outer try");
		try {
			int a=10;
			int b=0;
			System.out.println(a/b);
		}catch(ArithmeticException e) {
			System.out.println("inner catch: "+e);
		}
		String s=null;
		System.out.println(s.length());
	}catch(NullPointerException e) {
		System.out.println("outer catch: "+ e);
		e.printStackTrace();
		System.out.println(e.getMessage());
		
	}
}
}
