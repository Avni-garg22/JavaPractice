package scannerClass;
import java.util.*;

public class switchCondition {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	String input=s.nextLine();
	
	switch(input) {
	case "Monday" : {
		System.out.println("Poha");
	}
	break;
	case "Tuesday" : {
		System.out.println("Parantha");
	}
	break;
	case "Wednesday" : {
		System.out.println("Upma");
	}
	case "Thursday" : {
		System.out.println("Idli");
	}
	break;
	case "Friday" : {
		System.out.println("Dosa");
	}
	break;
	case "Saturday" : {
		System.out.println("Dalia");
	}
	break;
	case "Sunday" : {
		System.out.println("Sandwitch");
	}
	break;
	}
}
}
