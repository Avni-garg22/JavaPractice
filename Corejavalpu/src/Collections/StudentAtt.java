package Collections;

public class StudentAtt {
int rollno;
String studentname;
boolean attendance;

StudentAtt(int rollno, String studentname, boolean attendance) {
    this.rollno = rollno;
    this.studentname = studentname;
    this.attendance = attendance;
}

@Override
public String toString() {
    return "Roll No: " + rollno +
           ", Name: " + studentname +
           ", Attendance: " + (attendance ? "Present" : "Absent");
}


public void update() {
	attendance=!attendance;
}

void displayStudent() {
    System.out.println(
        "Roll No: " + rollno +
        ", Name: " + studentname +
        ", Attendance: " + (attendance ? "Present" : "Absent")
    );
}
}
