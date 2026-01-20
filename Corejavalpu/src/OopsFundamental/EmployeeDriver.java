package OopsFundamental;

public class EmployeeDriver {
public static void main(String[] args) {
	Employee e=new Employee(); //e obj is created->two non static variables will be there loaded with default 0 value
	e.eid=101;
	e.ename="Dinga";
	System.out.println(e.eid);
	System.out.println(e.ename);
	
	Employee e2=new Employee(); 
	e2.eid=102;
	e2.ename="Dingi";
	System.out.println(e2.eid);
	System.out.println(e2.ename);
}
}
