package OopsFundamental;

public class NonStaticInitialiser {
int a=25;
{
	System.out.println(a);
	System.out.println("from IIB-1");
}
{
	System.out.println("from IIB-2");
}
public static void main(String[] args) {
	NonStaticInitialiser i=new NonStaticInitialiser();
	System.out.println("main mein");
	NonStaticInitialiser i2=new NonStaticInitialiser();
	
}
}
