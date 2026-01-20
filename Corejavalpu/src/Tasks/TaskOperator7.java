package Tasks;

public class TaskOperator7 {
	public static void main(String[] args) {
		
		int quantity=9;
		boolean fastmoving=false;
		boolean discontinued=false;
		
		boolean check=(!discontinued && quantity<10 || fastmoving)? true : false;
		System.out.println(check? quantity+=100 : "have enough");
	}
}
