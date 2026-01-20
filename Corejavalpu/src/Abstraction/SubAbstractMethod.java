package Abstraction;

 public class SubAbstractMethod extends AbstractMethod {

	 //override
	 void add(int a,int b) {
		 System.out.println(a+b);
	 }
	 
	 public static void main(String[] args) {
		SubAbstractMethod s=new SubAbstractMethod();
		s.add(10, 20);
	}
}
