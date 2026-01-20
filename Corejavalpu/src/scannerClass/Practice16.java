package scannerClass;
import java.util.*;

public class Practice16 {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int speed=s.nextInt();
		
		if(speed>120)
			System.out.println("License cancelled");
		else if(speed<120 && speed>90)
			System.out.println("heavy fine");
		else if(speed<89 && speed>60)
			System.out.println("Normal fine");
		else 
			System.out.println("No fine");
	}

}
