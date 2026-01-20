package Tasks;

public class TaskOperator5 {
public static void main(String[] args) {
	double attendance=50.0;
	String physically="healthy";
	boolean Approval=true;
	
	boolean check=( Approval && attendance<60.0 || physically=="challenged");
	System.out.println(check ?"Time Extra": "No extra time");
}
}
