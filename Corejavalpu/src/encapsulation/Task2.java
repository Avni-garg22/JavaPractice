package encapsulation;

public class Task2 {
private int balance;

public Task2(int balance) {
	this.balance=balance;
}

public void deposit(int amount) {
	if(amount>0) {
		balance=balance+amount;
	}else
		System.out.println("invalid deposit amount");
}

public int getBalance() {
	return balance;
}

public static void main(String[] args) {
	Task2 t=new Task2(2000);
	t.deposit(2000);
	
	System.out.println(t.getBalance());
}
}
