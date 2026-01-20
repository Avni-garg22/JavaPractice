package MethodChaining;

public class Task1 {
private String name;
private int price;
private double discount;
private int quantity;

public Task1 setName(String name) {
	this.name=name;
	return this;
}
public Task1  setPrice(int price) {
	this.price=price;
	return this;
}
public Task1  setDiscount(double discount) {
	this.discount=discount;
	return this;
}
public Task1  setQuantity(int quantity) {
	this.quantity= quantity;
	return this;
}

public double calculate() {
	double finalPrice=price-(price*25/100);
	return quantity*finalPrice;
}

public static void main(String[] args) {
	Task1 t=new Task1().setName("Shirt").setPrice(1000).setDiscount(25.0).setQuantity(4);
	System.out.println(t.calculate());
}

}
