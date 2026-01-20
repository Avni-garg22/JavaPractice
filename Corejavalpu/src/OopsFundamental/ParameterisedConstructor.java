package OopsFundamental;

public class ParameterisedConstructor {
int eid;
ParameterisedConstructor (int eid){
	eid=eid; //local variable given preference
}
 
public static void main(String[] args) {
	ParameterisedConstructor e=new ParameterisedConstructor (101);
	System.out.println(e.eid);
}

}
