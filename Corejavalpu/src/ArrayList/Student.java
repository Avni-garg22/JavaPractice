//You did not override toString() in your Student class.
//So Java uses the default toString() from Object class.

package ArrayList;

public class Student {
int id;
String name;

//constructor to initialise
Student(int id, String name){
	this.id=id;
	this.name=name;
}

//Java prints reference when toString() is not overridden in a class.
@Override
public String toString() {
    return "Student{id=" + id + ", name='" + name + "'}";
}

}
