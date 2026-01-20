package Tasks;

public class TaskOperator6 {
public static void main(String[] args) {
	int speed=50;
	boolean emergencyService=false;
	int penalty=0;
	
	String checkFine=((speed>60 && emergencyService)?"Fine":"NoFine");
	System.out.println(checkFine=="Fine"? penalty+500: penalty);
}
}
