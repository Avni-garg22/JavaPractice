package Comparable;
import java.util.*;

 class Student implements Comparable<Student>{
int rollNo;
String name;
double marks;
Student(int rollNo,String name,double marks){
	this.marks=marks;
	this.name=name;
	this.rollNo=rollNo;
}
public int getroll() {
	return rollNo;
}
public String getname() {
	return name;
}
public double getmarks() {
	return marks;
}

public String toString() {
	return "RollNo: "+rollNo+" ,Name: "+name+" ,Marks: "+marks;
}

public int compareTo(Student s) {
	return Double.compare(this.marks, s.marks);
}
}

public class StudentDriver{
	public static void main(String[] args) {
	ArrayList<Student> ar=new ArrayList<>();
	ar.add(new Student(101,"Alice",85));
	ar.add(new Student(102,"Bob",72));
	ar.add(new Student(103,"Charlie",90));
	ar.add(new Student(104,"Diana",78));
	
	System.out.println(ar);
	System.out.println("Before Sorting: ");
	for(Student s:ar) {
		System.out.println(s);
	}
	System.out.println("After Sorting: ");
	Collections.sort(ar);
	for(Student s:ar) {
		System.out.println(s);
	}
	}
	}
