package LinkedList;
import java.util.*;


public class Employee {
	int eid;
	String ename;
Employee(int eid,String ename){
	this.eid=eid;
	this.ename=ename;
}

//public String toString() {
//    return eid + " " + ename;
//}

public static void main(String[] args) {
	LinkedList<Employee> l=new LinkedList<>();
   Employee e=new Employee(101,"Avi");
   Employee e1=new Employee(102,"shubvi");
   Employee e2=new Employee(103,"Avnni");
   l.add(e);
   l.add(e1);
   l.add(e2);
   for(Employee el: l) {
   System.out.println(el.eid + " " +el.ename);
   }
   System.out.println();

   Iterator<Employee> it=l.iterator();
   int id=102;
   while(it.hasNext()) {
	   Employee ec=it.next();
	   if(ec.eid == id) {
		   it.remove();
	   }
   }
   for(Employee p: l) {
	   System.out.println(p.eid+" "+ p.ename);
   }
}

}
