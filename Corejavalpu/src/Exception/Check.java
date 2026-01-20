package Exception;

import java.util.Scanner;

public class Check {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int age=s.nextInt();
	try {
		checkAge(age);
	}
	catch(InvalidAgeExaception i) {
		System.out.println(i.getMessage());
	}
}

public static void checkAge(int age) throws InvalidAgeExaception{
	if(age>18) {
		System.out.println("eligible");
}
else {
	//throws an object explicityly
	throw new InvalidAgeExaception("min age should be 18");
}
}
}
