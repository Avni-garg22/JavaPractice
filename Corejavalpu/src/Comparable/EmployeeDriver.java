package Comparable;
import java.util.*;

public class EmployeeDriver {
public static void main(String[] args) {
	ArrayList<Employee> ar=new ArrayList<>();
	ar.add(new Employee(1,"avi",1020));
	ar.add(new Employee(2,"svi",1070));
	ar.add(new Employee(3,"avi",2000));
	
	Collections.sort(ar);
	
	for(Employee c: ar) {
		System.out.println(c);
	}
}
}
