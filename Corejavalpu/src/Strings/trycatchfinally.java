package Strings;

public class trycatchfinally {
public static void main(String[] args) {
	System.out.println("hai.....!");
	int arr[]= {1,2,3,4};
	try {
		System.out.println(10/1);
		try {
			System.out.println(arr[9]);
		}
		catch(StringIndexOutOfBoundsException b){
			System.out.println("string handledd");
		}
		catch(Exception e) {
			System.out.println("array handled yeah with parent exception");
		}
		finally {
			System.out.println("from inner finally....");
		}
		
	}
	catch(NullPointerException e) {
		System.out.println("handledd;;;");
	}
	catch(ArithmeticException e) {
		System.out.println("Arithmetic handledd;;;");
	}
	finally {
		System.out.println("from outer finally....");
	}
	System.out.println("out of blocks");
}
}
