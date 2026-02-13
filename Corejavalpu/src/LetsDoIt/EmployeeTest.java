package LetsDoIt;
import java.util.*;
import java.lang.*;

class Employee{
	int id;
	String designation;
	Employee(int id,String designation){
		this.id=id;
		this.designation=designation;
	}
	
}

public class EmployeeTest {
	List<Employee> l=new ArrayList<>();
	
	 void addEmployee(int employeeId,String designation) {
		Employee e=new Employee(employeeId,designation);
		l.add(e);
	}
	void updateDesignation(int employeeId,String newDesignation) {
		for(Employee e:l) {
			if(e.id==employeeId) {
				e.designation=newDesignation;
				break;
			}
		}
	}
	
public static void main(String[] args) {
	EmployeeTest em=new EmployeeTest();
	Scanner sc=new Scanner(System.in);
	while(sc.hasNext()) {
	char ch=sc.next().charAt(0);
	if(ch=='A') {
	int id=sc.nextInt();
	String des=sc.next();
	em.addEmployee(id,des);}
	else if(ch=='U') {
		int d=sc.nextInt();
		String newd=sc.next();
		em.updateDesignation(d,newd);
		System.out.println(d+" "+newd);
	}
			
	}	
}
}
