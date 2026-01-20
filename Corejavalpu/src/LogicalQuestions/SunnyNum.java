package LogicalQuestions;
import java.util.*;

public class SunnyNum {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	int a=n+1;
	boolean check=false;
	for(int i=a/2;i>=1;i--) {
		if(i*i==a) {
			check=true;
			System.out.println("Sunny");
		    break;
		}
	}
	if(check==false)
	{System.out.println("not Sunny");
		
	}
	
}
}
