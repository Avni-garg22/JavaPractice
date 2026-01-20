package UpCasting;

public class MainPerson {
public static void main(String[] args) {
	Employee e=new Employee("avi",50,10,20);
	PersonEmp p=e;  //upcasting of e - e in person container  (in order to achieve generalisation)
	//downcasting is done explicitly (after  this u can hv access everything)
	Employee e1=(Employee)p; //downcasting 
	System.out.println(e1.name);
	System.out.println(e1.Id);
	
	System.out.println(p.name);
	System.out.println(p.age);
//	System.out.println(p.Id);    //---can't do this after upcasting member of child are not accessesible-can do with downcasting
}
}
