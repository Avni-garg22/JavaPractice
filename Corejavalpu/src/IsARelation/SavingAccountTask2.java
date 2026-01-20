package IsARelation;

public class SavingAccountTask2 extends AccountTask2{
int interest;
	void interestCal() {
		if(amount<6000 && amount>1000) {
			interest=100;
		
		}else if(amount>1000) {
			interest=50;
			
		}else {
			interest=10;
			
		}
			
	}
	
	void display() {
		System.out.println(interest);
		System.out.println(accountNo);
		System.out.println(amount);
	}
	
	public static void main(String[] args) {
		SavingAccountTask2 s=new SavingAccountTask2();
		s.AccountTask2(78976543l,2000);
		s.interestCal();
		s.display();
	}
}
