package scannerClass;
import java.util.*;

public class Practice14 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int rating=s.nextInt();
	if(rating==5)
		System.out.println("30% hike");
	else if(rating==4)
		System.out.println("20% hike");
	else if(rating==3)
		System.out.println("10% hike");
	else if(rating<3)
		System.out.println("No hike");
	else
		System.out.println("Error");
	
}
}
