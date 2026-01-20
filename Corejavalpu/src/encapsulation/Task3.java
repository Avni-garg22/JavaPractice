//A company wants to ensure employee salary cannot be negative
//and should not be accessed directly.

package encapsulation;

public class Task3 {
private int salary;

public void setSalary(int salary) {
	if(salary>0)
		this.salary=salary;
	else
		System.out.println("salary not valid");
}

public int getSalary() {
	return salary;
}

public static void main(String[] args) {
	Task3 t=new Task3();
	t.setSalary(-2000);
System.out.println(t.getSalary());
}
}
