package Exception;

import java.util.Scanner;

public class BankAccount{
	
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int currentA=s.nextInt();
	int amount=s.nextInt();
	try {
	withrawal(currentA,amount);
	}
	catch(InsufficientBalanceException e) {
		System.out.println(e.getMessage());
	}
}

public static void withrawal(int currentA,int amount) throws InsufficientBalanceException{
	
	if(currentA<amount) {
		throw new InsufficientBalanceException("Insufficent balance");
	}

}
}

class InsufficientBalanceException  extends Exception{
	InsufficientBalanceException(String msg){
		super(msg);
	}
}

