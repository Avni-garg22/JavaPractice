package ObjectCreation;

public class Student {
int id;
String name;
Student(int id,String name){
	this.id=id;
	this.name=name;
	}

//override toSrring to print properties

public String toString() {  
	return "sid: "+ id+" , "+"sname: "+name;
}

//override equals method for comparing content
public boolean equals(Object obj) {
	Student s3=(Student)obj;  //down casted to access student members
	return this.id==s3.id && this.name.equals(s3.name);
	
}
public static void main(String[] args) {
	Student s=new Student(101,"Avi");
	System.out.println(s); //reference will be generated
	System.out.println(s.toString());
	
	//.equals() method: currObjRef.equals(passedRef)
	
	Student s1=new Student(100,"Shubhi");
	Student s2=new Student(100,"Shubhi");
	System.out.println(s1.equals(s2)); //compare ref without override therefore we override it
	System.out.println(s1==s2); //compare reference
}
}
