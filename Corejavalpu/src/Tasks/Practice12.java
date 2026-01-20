package Tasks;

public class Practice12 {
public static void main(String[] args) {
	//Insurance Premium decision
	int age=40;
	boolean smoking=true;
	boolean drinking=true;
	int score=6;
	System.out.println((age>=25 && !smoking && !drinking && score>=8)? "Eligible" : "Not eligible");
	
}
}
