package OopsFundamental;

public class NonStaticVariable2 {
public static void main(String[] args) {
	NonStaticVariable b1=new NonStaticVariable(); //can use diff. class to create object
	NonStaticVariable b2=b1;
	NonStaticVariable b3=b2;
	
	System.out.println(b3==b2);
}
}
