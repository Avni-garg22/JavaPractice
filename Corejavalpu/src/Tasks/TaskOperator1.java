package Tasks;

public class TaskOperator1 {
 public static void main(String[] args) {
	 int marks=80;
	 double attendance=85;
	 String eligibility= ((marks>=40 && attendance>75)? "Pass": "Fail");
	 System.out.println(eligibility);
	 System.out.println(eligibility=="Pass"? marks+5: marks);
	 }
}
