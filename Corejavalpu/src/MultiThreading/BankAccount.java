package MultiThreading;

public class BankAccount extends Thread{
	int balance=2000;
	
	public void run() {
		withraw(1000);
	}
	
public void withraw(int withdrawal) {
	if(balance>=withdrawal) {
	balance=balance-withdrawal;
	System.out.println(balance);
	}else
		System.out.println("not enough");
}
}
