package Inheritance;

public class Triangle extends Shape{
int base;
int height;

Triangle(int base,int height){
	super("triangle");
	this.height=height;
	this.base=base;
	
}
void display() {
	System.out.println("height"+height);
	System.out.println("base"+base);
}

void area() {
	System.out.println(0.5*base*height);
}
}
