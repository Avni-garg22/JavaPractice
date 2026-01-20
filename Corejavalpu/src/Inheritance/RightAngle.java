package Inheritance;

public class RightAngle extends Triangle{
	
	RightAngle(){
		super(10,20);
	}
	
public static void main(String[] args) {
	RightAngle r=new RightAngle();
	System.out.println(r.base);
	System.out.println(r.height);
	System.out.println(r.type);
	r.display();
	r.area();
}

}
