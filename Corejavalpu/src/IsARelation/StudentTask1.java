package IsARelation;

public class StudentTask1 extends PersonTask1{
int rollNo;
int marks;

void StudentTask1(int rollNo,int marks) {
	this.marks=marks;
	this.rollNo=rollNo;
}

void display() {
	System.out.println(rollNo);
	System.out.println(marks);
	System.out.println(name);
	System.out.println(age);
}
public static void main(String[] args) {
	StudentTask1 s=new StudentTask1();
	s.PersonTask1("avi",16);
	s.StudentTask1(10,70);
	s.display();
}
}
