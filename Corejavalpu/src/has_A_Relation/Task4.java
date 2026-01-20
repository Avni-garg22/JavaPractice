//4.A BankAccount has a Customer object. The customer details should be 
//initialized immediately when an account is created.
package has_A_Relation;

public class Task4 {
private String name;

Task4(String name){
	this.name=name;
}

public String getName() {
	return name;
}

private Task4Customer c=new Task4Customer("Avni",1234098);
public Task4Customer getCustomer() {
	return c;
}
}
