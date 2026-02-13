package Collections;

public class AttendanceApp {
public static void main(String[] args) {
	AttendanceManager s=new AttendanceManager();
	s.addStudent(new StudentAtt(10,"Avi",true));
	s.addStudent(new StudentAtt(11,"Avni",true));
	s.addStudent(new StudentAtt(12,"Shubhi",false));
	
	System.out.println("All Students");
	s.displayStudent();
	
	System.out.println("\n Present Student: ");
	s.presentStudent();
	
	System.out.println("\n Absent Students: ");
	s.AbsentStudent();
	
	System.out.println("\n Update students: ");
	s.markAttendance(10);
	
	System.out.println("Updated one: ");
	s.displayStudent();
}
}
