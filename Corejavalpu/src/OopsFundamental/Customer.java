package OopsFundamental;

public class Customer {
int id;
String cname;
String address;

//constructor to initialize the variables 
Customer(int id){
	this.id=id;
	
}
Customer(int id,String cname){
	this.id=id;
	this.cname=cname;	
}

Customer(int id,String cname,String address){
	this.id=id;
	this.cname=cname;
	this.address=address;
	
}
public static void main(String[] args) {
	Customer c=new Customer (101);
	Customer c1=new Customer(101,"dinga");
	System.out.println(c.id);
	System.out.println(c.cname);
	System.out.println(c.address);
	
	System.out.println(c1.cname);
}

}
