package Exception;
import java.util.*;

public class InvalidAgeException extends Exception {
	

InvalidAgeException(String msg){
	super(msg);
}
}

class Test{
	
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int age=s.nextInt();
	
	try {
		checkAge(age);
	}catch(InvalidAgeException e) {
		System.out.println(e.getMessage());
	}	
}

public static void checkAge(int age) throws InvalidAgeException {
	if(age>18)
		System.out.println("good to go");
	else
		throw new InvalidAgeException("min age 18");
}
}
