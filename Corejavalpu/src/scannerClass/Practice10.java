package scannerClass;
import java.util.*;

public class Practice10 {
public static void main(String[] args) {
	
	Scanner s=new Scanner(System.in);
	int att=s.nextInt();
	
	if(att<75) {
		if(att<75 && att>60)
		System.out.println("light fine");
		else
			System.out.println("heavy fine");
	}
}
}
