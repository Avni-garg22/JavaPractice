package has_A_Relation;

public class CarT {
private String brand;

CarT(String brand){
	this.brand=brand;
}

public String getBrand() {
	return brand;
}

private Tyre[] t= {new Tyre("bnh"),new Tyre("abc"),new Tyre("sdc")};

public Tyre[] getTyre() {
	return t;
	
}

}
