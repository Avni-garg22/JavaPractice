package ArrayList;
import java.util.*;

public class Example2MainImportNT {
public static void main(String[] args) {
	
	//check Student class
	
	ArrayList a1=new ArrayList();
	a1.add(10);
	a1.add("wowho");
	System.out.println(a1);
	System.out.println(a1.get(0));
	
	//reference
	a1.add(new Student(101,"dingi")); //dont need to make object again for constructor
	Student s=new  Student(102,"dingaa");
	a1.add(s);
	System.out.println(a1);
	
	
    //check oject is present or not
	//This creates an empty list, It can store Student objects only- a->[]
	ArrayList<Student> a=new ArrayList<>();
	
	//new Student(101,"avi") → creates object in heap
	//Reference of object is stored in ArrayList
	//a → [ Student(101,"avi") ]
	a.add(new Student(101,"avi"));
	a.add(new Student(102,"shubhi"));
	a.add(new Student(101,"Avi"));
	a.add(new Student(101,"preeti"));
	
	Scanner sc=new Scanner(System.in);
	System.out.println("give id to check name");
	int n=sc.nextInt();

	boolean check=false;
	
	//It is a pointer-like object
	//Iterator position → | Student(101) | Student(102)
	Iterator<Student> i=a.iterator();
	
	//Is there any element after current position?
	while(i.hasNext()) {
		
		//Iterator moves forward...s1 → Student(101,"avi")
		Student s1 = i.next();
		if(s1.id==n) {
			check=true;
			System.out.println("Student "+s1.name+" exists");
		}
	}
	if(!check)
		System.out.println("not there");
	
	//User ID → Iterator → Student Object → ID Match → Name Print

	
}
}
