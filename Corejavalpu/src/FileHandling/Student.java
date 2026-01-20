//serialisation-whatever objects are there we are converting them in byte format
//marker interface- that does contain any methods, fields or properties inside itself
//byte to normal deserialization

package FileHandling;
import java.io.Serializable; 

public class Student implements Serializable {
	
	String name;
	int id;
	
public Student(String name, int id) {
	this.name=name;
	this.id=id;
}
}
