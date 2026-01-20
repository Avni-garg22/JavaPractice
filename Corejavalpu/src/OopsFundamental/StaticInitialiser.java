package OopsFundamental;

public class StaticInitialiser {
static int a=10;
static{
	System.out.println(a);
	System.out.println("from sib-1"); //first static initialiser get executed
}

public static void main(String[] args) {
	System.out.println("from main...!!"); //after static
}

static{
	
	System.out.println("from sib-2"); //after sib-1 
}
}
