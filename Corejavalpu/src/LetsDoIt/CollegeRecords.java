package LetsDoIt;
import java.util.*;

public class CollegeRecords {
	LinkedHashSet<Integer> l=new LinkedHashSet<>();
	public void addStudent(int studentId) {
		l.add(studentId);
	}
	public void printDetails() {
		for(int i:l) {
			System.out.println(i);
		}
		
		
	}
	
	public void update(int id,int newId) {
		if(l.contains(id)&& !l.contains(newId)) {
			l.remove(id);
			l.add(newId);
		}
	}
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	CollegeRecords r=new CollegeRecords();
	while(true) {
		String cmd=sc.next();
		if(cmd.equalsIgnoreCase("A")) {
			int id=sc.nextInt();
			r.addStudent(id);
		}else if(cmd.equalsIgnoreCase("P")) {
			r.printDetails();
		}else if(cmd.equalsIgnoreCase("U")) {
			int id=sc.nextInt();
			int newId=sc.nextInt();
			r.update(id, newId);
		}else
			break;
	}
}
}
