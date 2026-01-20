package Abstraction;
import java.util.*;

public class CalciVers1 extends AbstractCalVers1{
	 int add(int a,int b) {
		 return a+b;
	 }
	int sub(int a,int b) {
		return (a-b);
	}
	 int mul(int a,int b) {
		return (a*b);
	 }
	public double power(double a,double b) {
		return Math.pow(a,b);
	}
	
	public static void main(String[] args) {
		CalciVers1 c=new CalciVers1();
		System.out.println(c.add(10,20));
		System.out.println(c.sub(20,10));
		System.out.println(c.mul(10,20));
		System.out.println(c.power(10,20));
	}
}
