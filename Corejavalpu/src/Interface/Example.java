package Interface; 

public interface Example {
//static method
	static void demo() {
		System.out.println("haiiii");
	}
	//non static methid //by default public abstract
	//cant take concrete method inside interface 
//	void test() {
//		
//	}
	
	int a=10;
	//constructor - cant make initializers(non static initializer)
	Example(){
		System.out.println("waah! ye bhi nahi kr skte interface mein");
	}
	public static void main(String[] args) {
		//a=15; // it means variable inside interface are final- can't reinitialize it here (in normal class we can do that but here not)
		System.out.println(a);
		//Example e=new Example();   //cant make object of interface
	}
	
	//default and private are possible only non-static is not allowed
}
