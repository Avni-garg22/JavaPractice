package has_A_Relation;

public class Car2 {
private String brand;
Car2(String brand){
	this.brand=brand;
}

public String getBrand() {
	return brand;
}

private Engine2 e=new Engine2(1200);
public Engine2 getEngine2() {
	return e;
}

}
