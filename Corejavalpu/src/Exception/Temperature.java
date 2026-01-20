package Exception;
import java.util.*;

public class Temperature {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter temperature: ");
	int temp=sc.nextInt();
	Temperature t=new Temperature();
	
	try {
		t.tempCheck(temp);
	}catch(TemperatureOutOfRangeException e) {
		System.out.println(e.getMessage());
	}
}

void tempCheck(int temp) throws TemperatureOutOfRangeException{
	if(temp<-50 || temp>100) {
		throw new TemperatureOutOfRangeException("Temperature Out Of Range: "+ temp);
	}else
		System.out.println("safe temp: "+temp);
}
}

class TemperatureOutOfRangeException extends Exception{
	TemperatureOutOfRangeException (String s){
		super(s);
	}
	
}
