package has_A_Relation;

public class LazyCar {
private int price;

public int getPrice() {
	return price;
}

public void setPrice(int price) {
	this.price = price;
}

LazyCar(int price){
	this.price=price;
}

//achieve lazy instantiation
LazyTyre[] tyres=new LazyTyre[2];
//helper method
public void create() {
	if(tyres[0]==null) {
	 tyres[0]=new LazyTyre("MRF");
	}
}
}
