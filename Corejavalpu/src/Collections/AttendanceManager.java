package Collections;
import java.util.*;

public class AttendanceManager {
ArrayList<StudentAtt> students=new ArrayList<>();
public void addStudent(StudentAtt s) {
	students.add(s);
}

public void markAttendance(int rollno) {
	for(StudentAtt s:students) {
		if(s.rollno==rollno) {
			s.update();
			break;
		}
	}
}

void displayStudent() {
	for(StudentAtt s:students) {
		System.out.println(s);
	}
}

void presentStudent() {
	for(StudentAtt s:students) {
		if(s.attendance) {
			s.displayStudent();
		}
	}
}
	void AbsentStudent() {
		for(StudentAtt s:students) {
			if(!s.attendance) {
				s.displayStudent();;
			}
		}
	}


}
