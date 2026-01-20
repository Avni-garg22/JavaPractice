package Inheritance;
//loading process w.r.t object
public class Sub1 extends Super1{
	
	Sub1(){
		
		System.out.println("from child constructor");
	}

	public static void main(String[] args) {
		 Sub1 s=new Sub1(); // we just made object but we hv constructor with no arg so child constructor will be called
		//now compiler will see for this its not there so it created super() by default; which will call parent class constructor 
	    //constructor chaining will take place
	}
}
