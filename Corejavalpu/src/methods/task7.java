package methods;

public class task7 {
public static void main(String[] args) {
	System.out.println(atm(1000,200));
}
public static int atm(int balance,int withdrawal) {
	return balance-withdrawal;
}
}
