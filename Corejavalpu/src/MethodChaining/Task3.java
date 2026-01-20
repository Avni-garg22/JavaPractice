package MethodChaining;

public class Task3 {
private String brand;
private int price;
private String color;
private int warranty;

public Task3 setBrand(String brand) {
	this.brand=brand;
	return this;
}
public Task3 setPrice(int price) {
	this.price=price;
	return this;
}
public Task3 setColor(String color) {
	this.color=color;
	return this;
}
public Task3 setWarranty(int warranty) {
	this.warranty=warranty;
	return this;
}

public void display() {
	System.out.println(brand);
	System.out.println(price);
	System.out.println(color);
	System.out.println(warranty);
}

public static void main(String[] args) {
	Task3 t=new Task3().setBrand("Apple").setPrice(100000).setColor("Black").setWarranty(10);
	t.display();
}

}
