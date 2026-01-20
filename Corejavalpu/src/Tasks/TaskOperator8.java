package Tasks;

public class TaskOperator8 {
	public static void main(String[] args) {
		String username="Avni123";
		long password=12456;
		boolean lock=false;
		int attempts=4;
		boolean check= (username=="Avni123" && password==123456 && !lock && attempts<=4);
		System.out.println(check?"open": "loginAgain" ); 
	}
}
