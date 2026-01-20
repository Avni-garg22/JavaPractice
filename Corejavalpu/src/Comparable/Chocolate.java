package Comparable;
import java.util.*;

public class Chocolate implements Comparable<Chocolate>{
int cid;
String name;
double price;

Chocolate(int cid, String name,double price){
	this.cid=cid;
	this.name=name;
	this.price=price;
}

//override toString()
public String toString() {
	return cid+ " "+name+ " "+price;
}

//ovverride the compareTo

public int compareTo(Chocolate t) {
	return this.cid-t.cid;
}
}
