package Comparable;
import java.util.*;

public class Employee implements Comparable<Employee>{
	int id;
	String name;
	int salary;
	Employee(int id,String name,int salary){
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
   
	public String toString() {
		return id+ " "+name+ " "+salary;
	}
	
	public int compareTo(Employee e) {
		return this.name.compareTo(e.name);
	}
}
