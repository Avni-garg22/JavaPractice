package OopsFundamental;

public class ParameterisedConstructor1 {
int eid;
ParameterisedConstructor1(int eid){
	this.eid=eid;
}
public static void main(String[] args) {
	ParameterisedConstructor1 e=new ParameterisedConstructor1(101);
	System.out.println(e.eid);
}
}
