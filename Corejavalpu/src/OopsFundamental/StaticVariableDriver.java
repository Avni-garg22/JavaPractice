package OopsFundamental;

public class StaticVariableDriver {
public static void main(String[] args) {
	StaticVariable b1=new StaticVariable("stranger thing");
	StaticVariable b2=new StaticVariable("harry potter");
	
	b1.count=3;
	
	System.out.println(b2.count);
	System.out.println(b1.book);
	StaticVariable b3=new StaticVariable("hiiiiii");
	System.out.println(b3.count);
}
	
}

