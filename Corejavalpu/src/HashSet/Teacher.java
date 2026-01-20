package HashSet;

public class Teacher {
int id;
String name;

Teacher(int id, String name){
	this.id=id;
	this.name=name;
}

public int getId() {
	return id;
}

public String getName() {
	return name;
}

public String toString() {
	return id+ " "+name;
}
}
