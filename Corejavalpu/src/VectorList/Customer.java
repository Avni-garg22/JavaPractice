package VectorList;
import java.util.*;

public class Customer {
	int id;
	String name;
	
Customer(int id,String name){
	this.id=id;
	this.name=name;
}


//override
public String toString() {
	return id+ " "+name;
}

public static void main(String[] args) {
	Vector<Customer> v=new Vector<>();
	
	v.add(new Customer(101,"Avi"));
	v.add(new Customer(102,"gunnu"));
	v.add(new Customer(103,"Preeti"));
	v.add(new Customer(104,"Shubhi"));
	
	
	Iterator<Customer> it=v.iterator();
	String name="Avi";
	int id=104;
	while(it.hasNext()) {
		Customer c=it.next();
		if(c.name.equalsIgnoreCase(name)) {
			System.out.println(c.id + " "+c.name);
		}
		if(c.id==id) {
			it.remove();
		}
	}
	
	System.out.println(v);
	
	
	//one by one without toString
	for(Customer c:v) {
    System.out.println(c.id+ " "+c.name);
	}
}
}
