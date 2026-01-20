package Inheritance;

public class Main {
public static void main(String[] args) {
	//w.r.t parent className
	Super.demo();        //parent static
	// Super.test();    // (not possible non-static)
	//Super.demo1();     //(child static not possible)
	//Super.test1();  //(child non static not possible)
	
	//w.r.t. child class name
	
	Sub.demo();        //parent static
	Sub.demo1();       //child static
	// Sub.test();   (parent non static not possible)
	// Sub.test1();  (child non static not possible)
	
	//w.r.t. parent object reference
	Super p=new Super();
	p.demo();      //parent static
	//p.demo1();  //(child static not possible)
	p.test();     //parent non-static
	//p.test1();   //(child non static not possible)
	
	//w.r.t child object reference- everything possible like child and parent accessibility
	Sub c=new Sub();
	c.demo();  //parent static
	c.demo1();  //child static
	c.test();   //parent non-static
	c.test1();  //child non static
}
}
