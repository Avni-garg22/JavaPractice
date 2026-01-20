package has_A_Relation;
//depending 

public class Car {
	
private String brand;


public String getBrand() {
	return brand;
}
public Car setBrand(String brand) {
	this.brand = brand;
	return this;
}

//dependent ref as a property
//early means at time of creation only when car is created...engine obj is created
//storing engine ref inside car as a property
//early instantiation-> initializer
//take constructor or setter or getters
private Engine e=new Engine();
//getter method to return engine reference
public Engine getEngine() {
	return e; //return engine reference
}

}
