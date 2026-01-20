package Tasks;

public class TaskOperator9 {
		public static void main(String[] args) {
			int units=350;
			String customer="commercial";
			int bill=units*10;
			boolean check= units>300 || customer.equals("commercial") ;
			System.out.println(check? bill+=300 : bill);
		
	}
}
