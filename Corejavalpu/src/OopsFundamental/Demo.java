package OopsFundamental;

public class Demo {
	static int i;
	 static int c=1;
	int j;
void display() {
	 //inside method nothing is static or non static
	int k=10; //will not work without initialising
	
	System.out.println("from display....");
	System.out.println(i);
	System.out.println(j);
	System.out.println(c);
	System.out.println(k);
}
}
