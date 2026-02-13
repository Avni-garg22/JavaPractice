package LinkedList;
import java.util.*;


public class EmployeeIterator {
	int eid;
	String ename;
EmployeeIterator(int eid,String ename){
	this.eid=eid;
	this.ename=ename;
}

//public String toString() {
//    return eid + " " + ename;
//}

public static void main(String[] args) {
	LinkedList<EmployeeIterator> l=new LinkedList<>();
   EmployeeIterator e=new EmployeeIterator(101,"Avi");
   EmployeeIterator e1=new EmployeeIterator(102,"shubvi");
   EmployeeIterator e2=new EmployeeIterator(103,"Avnni");
   l.add(e);
   l.add(e1);
   l.add(e2);
   for(EmployeeIterator el: l) {
   System.out.println(el.eid + " " +el.ename);
   }
   System.out.println();

   Iterator<EmployeeIterator> it=l.iterator();
   int id=102;
   while(it.hasNext()) {
	   EmployeeIterator ec=it.next();
	   if(ec.eid == id) {
		   it.remove();
	   }
   }
   for(EmployeeIterator p: l) {
	   System.out.println(p.eid+" "+ p.ename);
   }
}

}
