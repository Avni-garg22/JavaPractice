package Tasks;

public class Practice3 {
public static void main(String[] args) {
	//bank check loan eligibility
	int age=26;
	int salary=20000;
	int score=1000;
	System.out.println((age<21 && age>60 && salary>=25000 && score>=700)?"Eligible": "Not eligible");
}
}
