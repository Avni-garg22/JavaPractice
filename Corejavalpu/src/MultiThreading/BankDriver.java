package MultiThreading;

public class BankDriver {
	
public static void main(String[] args) {
	BankAccount b=new BankAccount();
	Thread t=new Thread(b);
	t.start();	
  }

}
