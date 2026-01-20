package Interface;

abstract class Car {
private boolean isSedan;
private int seats;

public void setCar(int seats,boolean isSedan) {
	this.seats=seats;
	this.isSedan=isSedan;
}
public int getseats() {
	return seats;
}

public boolean getisSedan() {
	return isSedan;
}

abstract int getMileage();
}
