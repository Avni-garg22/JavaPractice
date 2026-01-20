package encapsulation;

public class Task6 {
private int age;

Task6(int age){
	if(age>5 && age<25)
	  this.age=age;
	else
		this.age=0;
}

public void setAge(int age) {
	if(age>5 && age<25)
		  this.age=age;
		else
			System.out.println("not valid age");
}

public int getAge() {
	return age;
}

public static void main(String[] args) {
	Task6 t=new Task6(10);
	t.setAge(70);
	t.setAge(34);
	System.out.println(t.getAge());
}

}
