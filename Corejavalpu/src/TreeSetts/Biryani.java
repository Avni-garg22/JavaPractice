package TreeSetts;

import java.util.*;

public class Biryani {
int id;
String type;
int price;

Biryani(int id,String type, int price){
	this.id=id;
	this.type=type;
	this.price=price;
}

public String toString() {
	return id+" "+type+" "+price;
}

}
